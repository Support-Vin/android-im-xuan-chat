package com.tiocloud.chat.feature.main.mvp;

import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.lzy.okgo.cache.CacheMode;
import com.tiocloud.account.feature.login.LoginActivity;
import com.tiocloud.chat.event.ChatNumEvent;
import com.tiocloud.chat.event.UpdateFriendApplyNumEvent;
import com.tiocloud.chat.feature.main.model.MainTab;
import com.tiocloud.chat.mvp.socket.SocketPresenter;
import com.tiocloud.chat.preferences.TioMemory;
import com.tiocloud.chat.util.AppUpdateTool;
import com.tiocloud.jpush.PushLauncher;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.audiorecord.tio.TioBellVibrate;
import com.watayouxiang.db.dao.ChatListTableCrud;
import com.watayouxiang.db.dao.CurrUserTableCrud;
import com.watayouxiang.db.prefernces.TioDBPreferences;
import com.watayouxiang.db.table.ChatListTable;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.request.UserCurrReq;
import com.watayouxiang.httpclient.model.response.UserCurrResp;
import com.watayouxiang.imclient.TioIMClient;
import com.watayouxiang.imclient.event.TioNumEvent;
import com.watayouxiang.imclient.model.body.MsgTip;
import com.watayouxiang.imclient.model.body.wx.WxFriendChatNtf;
import com.watayouxiang.imclient.model.body.wx.WxGroupChatNtf;
import com.watayouxiang.imclient.model.body.wx.WxUserSysNtf;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/**
 * author : TaoWang
 * date : 2020-02-12
 * desc :
 */
public class MainPresenter extends MainContract.Presenter {
    private final SocketPresenter socketPresenter;
    private AppUpdateTool appUpdateTool;

    private int count = 0;
    private int lastFriendApplyNum = 0;
    private int lastCharNum = 0;

    public MainPresenter(MainContract.View view) {
        super(new MainModel(), view, true);
        socketPresenter = new SocketPresenter(() -> getView().getActivity());
    }

    @Override
    public void detachView() {
        super.detachView();
        socketPresenter.detachView();
        if (appUpdateTool != null) {
            appUpdateTool.release();
        }
    }

    @Override
    public void init() {
        BarUtils.transparentStatusBar(getView().getActivity());
        getView().initViews();
        connectSocket();
        initCount();
        initUserInfo();
    }

    private void initUserInfo() {
        UserCurrReq userCurrReq = new UserCurrReq();
        userCurrReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        userCurrReq.setCancelTag(this);
        userCurrReq.get(new TioCallback<UserCurrResp>() {
            @Override
            public void onTioSuccess(UserCurrResp userCurrResp) {
                getView().initFlag(userCurrResp);
            }

            @Override
            public void onTioError(String msg) {

            }
        });
    }

    @Override
    public void checkAppUpdate() {
        ThreadUtils.getMainHandler().postDelayed(() -> {
            if (appUpdateTool == null) {
                appUpdateTool = new AppUpdateTool(getView().getMainActivity());
            }
            appUpdateTool.checkUpdateNormal();
        }, 300);
    }

    @Override
    public void clearAllNotifications() {
        PushLauncher.getInstance().clearAllNotifications();
    }

    private void connectSocket() {
        socketPresenter.connectSocket(resp -> {
            switch (resp) {
                case UnLogin:
                case TokenNull:
                    LoginActivity.start(getView().getActivity());
                    socketPresenter.finishAllActivity();
                    break;
                case ImServerNull:
                    socketPresenter.exitApp();
                    break;
                case AlreadyConnect:
                case ConnectSuccess:
                    break;
            }
        });
    }


    private void initCount() {
        getModel().getApplyDataReq().get(new TioCallback<Integer>() {
            @Override
            public void onTioSuccess(Integer integer) {
                count -= lastFriendApplyNum;
                count += integer;
                lastFriendApplyNum = integer;
                getView().updateRedDot(MainTab.CHAT.tabIndex, count);
                TioIMClient.getInstance().getEventEngine().post(new TioNumEvent(1, lastFriendApplyNum));
            }

            @Override
            public void onTioError(String msg) {
            }
        });
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChatNumEvent(ChatNumEvent event) {
        count -= lastCharNum;
        count += event.num;
        lastCharNum = event.num;
        getView().updateRedDot(MainTab.CHAT.tabIndex, count);
        TioIMClient.getInstance().getEventEngine().post(new TioNumEvent(0, lastCharNum));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWxUserSysNtf(WxUserSysNtf ntf) {
        switch (ntf.code) {
            case 30:// 申请好友请求
            case 31:// 好友发生变更-新增
            case 32:// 好友发生变更-减员
            case 33:// 好友发生变更-信息修改
                initCount();
                break;
        }
    }

    // 更新好友申请数量的事件
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWxUserSysNtf(UpdateFriendApplyNumEvent event) {
        initCount();
    }


    // ====================================================================================
    // 发言过快提示
    // ====================================================================================

    // 消息提示
    // 发言过快提示
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMsgTip(MsgTip ntf) {
        String msg = ntf.msg;
        if (msg == null) return;
        TioToast.showShort(msg);
    }

    // ====================================================================================
    // 群聊私聊消息，响铃实现
    // ====================================================================================

    // 私聊通知
    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onWxFriendChatNtf(WxFriendChatNtf ntf) {
        if (ntf.readflag == 2// 未读消息
                && ntf.uid != TioDBPreferences.getCurrUid()// 不是自己发的消息
                && !StringUtils.equals(ntf.chatlinkid, TioMemory.getInChatLinkId())// 不在会话中
                && TioIMClient.getInstance().isHandshake()// 长连接已建立
                && CurrUserTableCrud.curr_isOpenMsgRemind(true)// 打开通知
                && notChatDND(ntf.chatlinkid)// 非消息免打扰
        ) {
            TioBellVibrate.getInstance().start(TioBellVibrate.Bell.MSG_NTF_P2P);
        }
    }

    // 群聊通知
    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onWxGroupChatNtf(WxGroupChatNtf ntf) {
        if (ntf.f != TioDBPreferences.getCurrUid()// 不是自己发的消息
                && !StringUtils.equals(ntf.chatlinkid, TioMemory.getInChatLinkId())// 不在会话中
                && TioIMClient.getInstance().isHandshake()// 长连接已建立
                && CurrUserTableCrud.curr_isOpenMsgRemind(true)// 打开通知
                && notChatDND(ntf.chatlinkid)// 非消息免打扰
        ) {
            TioBellVibrate.getInstance().start(TioBellVibrate.Bell.MSG_NTF_GROUP);
        }
    }

    private boolean notChatDND(String chatLinkId) {
        ChatListTable table = ChatListTableCrud.query_chatLinkId(chatLinkId);
        if (table != null) {
            return table.getMsgfreeflag() != 1;
        }
        return true;
    }
}
