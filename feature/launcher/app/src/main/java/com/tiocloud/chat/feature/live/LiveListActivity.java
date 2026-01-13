package com.tiocloud.chat.feature.live;

import static com.trtc.uikit.livekit.component.giftaccess.GiftSendDialog.TAG;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.gyf.immersionbar.ImmersionBar;
import com.lzy.okgo.model.Response;
import com.tencent.cloud.tuikit.engine.room.TUIRoomEngine;
import com.tencent.qcloud.tuicore.TUILogin;
import com.tencent.qcloud.tuicore.util.ToastUtil;
import com.tiocloud.chat.R;
import com.tiocloud.chat.databinding.ActivityLiveListBinding;
import com.tiocloud.chat.databinding.TioUserInfoActivityBinding;
import com.tiocloud.chat.feature.session.group.GroupSessionActivity;
import com.trtc.uikit.livekit.common.LiveIdentityGenerator;
import com.trtc.uikit.livekit.component.audiencelist.service.StringUtil;
import com.trtc.uikit.livekit.component.floatwindow.service.FloatWindowManager;
import com.trtc.uikit.livekit.component.roomlist.TUILiveListFragment;
import com.trtc.uikit.livekit.livestream.VideoLiveKit;
import com.trtc.uikit.livekit.livestream.state.RoomState;
import com.trtc.uikit.livekit.livestream.view.anchor.hongbao.panel.MsgAdapter;
import com.trtc.uikit.livekit.livestream.view.anchor.hongbao.panel.TioMsg;
import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.page.TioActivity;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TaoCallback;
import com.watayouxiang.httpclient.callback.TioCallbackImpl;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.request.ActChatReq;
import com.watayouxiang.httpclient.model.request.CreateGroupReq;
import com.watayouxiang.httpclient.model.response.ActChatResp;
import com.watayouxiang.httpclient.model.response.CreateGroupResp;
import com.watayouxiang.imclient.TioIMClient;
import com.watayouxiang.imclient.model.body.wx.WxChatItemInfoReq;
import com.watayouxiang.imclient.packet.TioPacket;
import com.watayouxiang.imclient.packet.TioPacketBuilder;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedList;

/**
 * 直播列表页
 */
public class LiveListActivity extends TioActivity {

    public static void start(Context context,int openflag) {
        Intent starter = new Intent(context, LiveListActivity.class);
        starter.putExtra("openflag",openflag);
        context.startActivity(starter);
    }

    private ActivityLiveListBinding binding;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 绑定布局
        binding = DataBindingUtil.setContentView(this, R.layout.activity_live_list);
        ImmersionBar.with(this)
                .titleBar(binding.toolbarLive)
                .statusBarDarkFont(false)
                .init();
        initLiveListFragment();
        initStartLiveView();
        initBackButton();
    }

    private void initStartLiveView() {
        Intent intent = getIntent();
        int openflag = intent.getIntExtra("openflag", 0);

        findViewById(R.id.iv_start).setOnClickListener(view -> {

            if (openflag != 1){
                FloatWindowManager floatWindowManager = FloatWindowManager.getInstance();
                if (floatWindowManager.isShowingFloatWindow()) {
                    RoomState roomState = floatWindowManager.getLiveStreamManager().getRoomState();
                    if (TextUtils.equals(roomState.ownerInfo.userId, TUILogin.getUserId())) {
                        ToastUtil.toastShortMessage(
                                view.getContext().getString(R.string.app_exit_float_window_tip));
                        return;
                    }
                }
                //创建群聊
                LinkedList<String> checkedIds = new LinkedList<>();
                checkedIds.add("100000");
                String uidList = StringUtil.list2String(checkedIds);
                CreateGroupReq createGroupReq = new CreateGroupReq("live_test_gu_ding", uidList);
                TioHttpClient.post(this, createGroupReq, new TaoCallback<BaseResp<CreateGroupResp>>() {
                    @Override
                    public void onSuccess(Response<BaseResp<CreateGroupResp>> response) {
                        CreateGroupResp data = response.body().getData();
                        if (data != null) {
                            ActChatReq actChatReq = ActChatReq.getGroup(data.getGroupId());
                            actChatReq.setCancelTag(this);
                            actChatReq.get(new TioCallbackImpl<ActChatResp>() {
                                @Override
                                public void onTioSuccess(ActChatResp actChatResp) {
                                    Log.i("yx===", "onTioSuccess: ");
                                    SPUtils.getInstance().put("LinkId", actChatResp.chat.id);
                                    SPUtils.getInstance().put("roomId", data.getGroupId());
                                    LiveIdentityGenerator identityGenerator = LiveIdentityGenerator.getInstance();
                                    //String roomId = identityGenerator.generateId(TUILogin.getUserId(), LiveIdentityGenerator.RoomType.LIVE);
                                    //Log.i("yx===", "onSuccess: live_100003"+roomId);
                                    VideoLiveKit.createInstance(getApplicationContext()).startLive(TUILogin.getUserId());
                                }

                                @Override
                                public void onTioError(String msg) {

                                }
                            });

                        } else {

                        }
                    }

                    @Override
                    public void onError(Response<BaseResp<CreateGroupResp>> response) {
                        super.onError(response);
                        Log.i(TAG, response.getException().getMessage());
                    }

                    @Override
                    public void onFinish() {
                        super.onFinish();

                    }
                });
            }else {
                ToastUtils.showShort("无直播权限");
            }
        });
    }

    private void initBackButton() {
        findViewById(R.id.iv_back).setOnClickListener(v -> finish());
    }

    private void initLiveListFragment() {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fl_live_list, new TUILiveListFragment());
        transaction.commit();
    }
}