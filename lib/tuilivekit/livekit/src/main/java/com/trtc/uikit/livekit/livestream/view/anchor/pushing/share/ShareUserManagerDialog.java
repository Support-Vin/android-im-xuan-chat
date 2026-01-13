package com.trtc.uikit.livekit.livestream.view.anchor.pushing.share;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.lzy.okgo.cache.CacheMode;
import com.trtc.tuikit.common.ui.PopupDialog;
import com.trtc.uikit.livekit.R;
import com.trtc.uikit.livekit.component.audiencelist.service.StringUtil;
import com.trtc.uikit.livekit.livestream.manager.LiveStreamManager;
import com.trtc.uikit.livekit.livestream.state.RoomState;
import com.trtc.uikit.livekit.livestream.view.anchor.pushing.usermanage.ConfirmDialog;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.callback.TioCallbackImpl;
import com.watayouxiang.httpclient.model.request.ActChatReq;
import com.watayouxiang.httpclient.model.request.MailListReq;
import com.watayouxiang.httpclient.model.response.ActChatResp;
import com.watayouxiang.httpclient.model.response.MailListResp;
import com.watayouxiang.imclient.TioIMClient;
import com.watayouxiang.imclient.model.body.wx.WxFriendChatReq;
import com.watayouxiang.imclient.model.body.wx.WxGroupChatReq;
import com.watayouxiang.imclient.packet.TioPacket;
import com.watayouxiang.imclient.packet.TioPacketBuilder;

import java.util.List;

public class ShareUserManagerDialog extends PopupDialog {
    private final Context            mContext;
    private final LiveStreamManager  mLiveStreamManager;
    private final RoomState  mRoomState;

    private RecyclerView recyclerViewTwo;
    private RecyclerView recyclerView;


    public ShareUserManagerDialog(@NonNull Context context, LiveStreamManager liveStreamManager, RoomState roomState) {
        super(context);
        mContext = context;
        mLiveStreamManager = liveStreamManager;
        mRoomState = roomState;
        initView();
    }



    private void initView() {
        View rootView = View.inflate(mContext, R.layout.livekit_share_user_manager, null);
        setView(rootView);
        bindViewId(rootView);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        recyclerView.setLayoutManager(linearLayoutManager);
        FriendAdapter friendAdapter = new FriendAdapter(recyclerView);

        MailListReq mailListReq = new MailListReq("1", null);
        mailListReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        mailListReq.setCancelTag(this);
        TioHttpClient.get(mailListReq, new TioCallback<MailListResp>() {
            @Override
            public void onTioSuccess(MailListResp mailListResp) {
                friendAdapter.setNewData(mailListResp.fd);
            }

            @Override
            public void onTioError(String msg) {

            }
        });

        friendAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(BaseQuickAdapter adapter, View view, int position) {
                List<MailListResp.Friend> data = adapter.getData();
                String name = data.get(position).remarkname;
                if (TextUtils.isEmpty(name)) {
                    name = data.get(position).nick;
                }
                ConfirmDialog confirmDialog = new ConfirmDialog(mContext);
                confirmDialog.setContent("确认分享直播间给好友"+name);
                confirmDialog.setPositiveText("确定");
                confirmDialog.setPositiveListener(v -> {
                    ActChatReq actChatReq = ActChatReq.getP2P(String.valueOf(data.get(position).uid));
                    actChatReq.setCancelTag(this);
                    actChatReq.get(new TioCallbackImpl<ActChatResp>() {
                        @Override
                        public void onTioSuccess(ActChatResp actChatResp) {
                            Log.i("yx===", "onTioSuccess: "+mRoomState.roomId);
                            WxFriendChatReq wxP2PChatReq = new WxFriendChatReq(Integer.parseInt(actChatResp.chat.id), Integer.parseInt(mRoomState.roomId), (byte) 3);
                            TioPacket packet = TioPacketBuilder.getWxFriendChatReq(wxP2PChatReq);
                            if (packet != null) {
                                TioIMClient.getInstance().sendPacket(packet);
                            }

                            dismiss();
                            ToastUtils.showShort("分享成功");
                        }

                        @Override
                        public void onTioError(String msg) {

                        }
                    });

                });
                confirmDialog.show();
            }
        });
    }

    private void bindViewId(View rootView) {
        recyclerView = rootView.findViewById(R.id.recyclerView);
        recyclerViewTwo = rootView.findViewById(R.id.recyclerViewTwo);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        recyclerViewTwo.setLayoutManager(linearLayoutManager);
        GroupAdapter groupAdapter = new GroupAdapter(recyclerViewTwo);

        groupAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(BaseQuickAdapter adapter, View view, int position) {
                List<MailListResp.Group> data = adapter.getData();
                ConfirmDialog confirmDialog = new ConfirmDialog(mContext);
                confirmDialog.setContent("确认分享直播间给群"+StringUtil.nonNull(data.get(position).name));
                confirmDialog.setPositiveText("确定");
                confirmDialog.setPositiveListener(v -> {
                    ActChatReq actChatReq = ActChatReq.getGroup(data.get(position).groupid);
                    actChatReq.setCancelTag(this);
                    actChatReq.get(new TioCallbackImpl<ActChatResp>() {
                        @Override
                        public void onTioSuccess(ActChatResp actChatResp) {
                            WxGroupChatReq body = new WxGroupChatReq(Integer.parseInt(actChatResp.chat.id), Integer.parseInt(mRoomState.roomId), (byte) 1);
                            TioPacket packet = TioPacketBuilder.getWxGroupChatReq(body);
                            if (packet != null) {
                                TioIMClient.getInstance().sendPacket(packet);
                            }
                            dismiss();
                            ToastUtils.showShort("分享成功");
                        }

                        @Override
                        public void onTioError(String msg) {

                        }
                    });

                });
                confirmDialog.show();
            }
        });

        MailListReq mailListReq = new MailListReq("2", null);
        mailListReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        mailListReq.setCancelTag(this);
        TioHttpClient.get(mailListReq, new TioCallback<MailListResp>() {
            @Override
            public void onTioSuccess(MailListResp mailListResp) {
                List<MailListResp.Group>  groups = mailListResp.group;
                // 数据
                for (int i = 0; i < groups.size(); i++) {
                    if ("live_test_gu_ding".equals(StringUtil.nonNull(groups.get(i).name))){
                        groups.remove(i);
                        i --;
                    }
                }
                // 组数统计头
                groupAdapter.setNewData(groups);
            }

            @Override
            public void onTioError(String msg) {

            }
        });
    }

}