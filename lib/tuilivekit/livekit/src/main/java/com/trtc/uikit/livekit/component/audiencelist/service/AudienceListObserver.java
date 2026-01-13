package com.trtc.uikit.livekit.component.audiencelist.service;

import static com.trtc.uikit.livekit.component.audiencelist.store.AudienceListState.FETCH_LIST_DURATION_MILLISECOND;
import static com.trtc.uikit.livekit.component.giftaccess.GiftSendDialog.TAG;

import android.text.TextUtils;
import android.util.Log;

import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.StringUtils;
import com.lzy.okgo.model.Response;
import com.tencent.cloud.tuikit.engine.room.TUIRoomDefine;
import com.tencent.cloud.tuikit.engine.room.TUIRoomEngine;
import com.tencent.cloud.tuikit.engine.room.TUIRoomObserver;
import com.tencent.trtc.TRTCCloud;
import com.trtc.uikit.livekit.component.audiencelist.store.AudienceListState;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TaoCallback;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.request.CreateGroupReq;
import com.watayouxiang.httpclient.model.request.GroupInfoReq;
import com.watayouxiang.httpclient.model.request.JoinGroupReq;
import com.watayouxiang.httpclient.model.request.KickGroupReq;
import com.watayouxiang.httpclient.model.request.OperReq;
import com.watayouxiang.httpclient.model.response.CreateGroupResp;
import com.watayouxiang.httpclient.model.response.GroupInfoResp;

import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class AudienceListObserver extends TUIRoomObserver {
    protected AudienceListService mAudienceListService;
    protected AudienceListState   mAudienceListState;
    private String mGroupId =  SPUtils.getInstance().getString("roomId");

    public AudienceListObserver(AudienceListService audienceListService) {
        mAudienceListService = audienceListService;
        mAudienceListState = mAudienceListService.mAudienceListState;
    }

    @Override
    public void onRoomDismissed(String roomId, TUIRoomDefine.RoomDismissedReason reason) {
        mAudienceListState.isRoomDismissed.setValue(true);
    }

    @Override
    public void onRoomUserCountChanged(String roomId, int userCount) {
        if (userCount > 0) {
            mAudienceListState.audienceCount.setValue(userCount - 1);
        }
    }

    @Override
    public void onRemoteUserEnterRoom(String roomId, TUIRoomDefine.UserInfo userInfo) {
        if (userInfo.userId.equals(mAudienceListState.ownerId)) {
            return;
        }
        for (TUIRoomDefine.UserInfo info : mAudienceListState.audienceList.getValue()) {
            if (info.userId.equals(userInfo.userId)) {
                return;
            }
        }
        Log.i("yx===", "onRemoteUserEnterRoom进入: "+mAudienceListState.audienceList.getValue());

        if (!StringUtils.isTrimEmpty(mGroupId)){
            String linkId = SPUtils.getInstance().getString("LinkId");
            if (!StringUtils.isTrimEmpty(linkId)){
                TUIRoomEngine.sharedInstance().getTRTCCloud().sendSEIMsg(linkId.getBytes(StandardCharsets.UTF_8),10);
            }
            LinkedList<String> checkedIds = new LinkedList<>();
            checkedIds.add(userInfo.userId);
            String uids = StringUtil.list2String(checkedIds);
            JoinGroupReq joinGroupReq = new JoinGroupReq(uids, mGroupId);
            TioHttpClient.post(this, joinGroupReq, new TaoCallback<BaseResp<String>>() {
                @Override
                public void onSuccess(Response<BaseResp<String>> response) {
                    String data = response.body().getData();
                    if (data != null) {

                    } else {

                    }
                }

                @Override
                public void onError(Response<BaseResp<String>> response) {
                    super.onError(response);
                    Log.i(TAG, response.getException().getMessage());
                }

                @Override
                public void onFinish() {
                    super.onFinish();
                }
            });
        }


        TUIRoomDefine.UserInfo audienceUser = new TUIRoomDefine.UserInfo();
        audienceUser.userId = userInfo.userId;
        audienceUser.userName = userInfo.userName;
        audienceUser.avatarUrl = userInfo.avatarUrl;
        audienceUser.userRole = userInfo.userRole;
        if (mAudienceListState.audienceList.getValue().size() < AudienceListState.ROOM_MAX_SHOW_USER_COUNT) {
            mAudienceListState.audienceList.getValue().add(audienceUser);
            mAudienceListState.audienceList.setValue(mAudienceListState.audienceList.getValue());
        } else if (System.currentTimeMillis() - mAudienceListState.lastFetchTime > FETCH_LIST_DURATION_MILLISECOND) {
            mAudienceListState.lastFetchTime = System.currentTimeMillis();
            mAudienceListService.getAudienceList();
        }
    }

    @Override
    public void onRemoteUserLeaveRoom(String roomId, TUIRoomDefine.UserInfo userInfo) {
        Iterator<TUIRoomDefine.UserInfo> iterator = mAudienceListState.audienceList.getValue().iterator();
        while (iterator.hasNext()) {
            TUIRoomDefine.UserInfo audienceUser = iterator.next();
            if (audienceUser.userId.equals(userInfo.userId)) {
                Log.i("yx===", "onRemoteUserEnterRoom离开: "+mGroupId);
                if (!StringUtils.isTrimEmpty(mGroupId)){
                    LinkedList<String> checkedIds = new LinkedList<>();
                    checkedIds.add(userInfo.userId);
                    String uids = StringUtil.list2String(checkedIds);
                    KickGroupReq kickGroupReq = new KickGroupReq(uids, mGroupId);
                    TioHttpClient.post(this, kickGroupReq, new TaoCallback<BaseResp<String>>() {
                        @Override
                        public void onSuccess(Response<BaseResp<String>> response) {
                            BaseResp<String> body = response.body();
                            String data = body.getData();
                            if (body.isOk()) {

                            } else {

                            }
                        }

                        @Override
                        public void onError(Response<BaseResp<String>> response) {
                            super.onError(response);
                            Log.i(TAG, response.getException().getMessage());
                        }

                        @Override
                        public void onFinish() {
                            super.onFinish();
                        }
                    });
                }
                iterator.remove();
                mAudienceListState.audienceList.setValue(mAudienceListState.audienceList.getValue());
                break;
            }
        }
    }

    @Override
    public void onUserInfoChanged(TUIRoomDefine.UserInfo userInfo, List<TUIRoomDefine.UserInfoModifyFlag> modifyFlag) {
        boolean hasChanged = false;
        Set<TUIRoomDefine.UserInfo> userList = mAudienceListState.audienceList.getValue();
        for (TUIRoomDefine.UserInfo info : userList) {
            if (TextUtils.equals(info.userId, userInfo.userId)) {
                if (modifyFlag.contains(TUIRoomDefine.UserInfoModifyFlag.USER_ROLE)) {
                    info.userRole = userInfo.userRole;
                    hasChanged = true;
                }
                break;
            }
        }
        if (hasChanged) {
            mAudienceListState.audienceList.setValue(mAudienceListState.audienceList.getValue());
        }
    }
}
