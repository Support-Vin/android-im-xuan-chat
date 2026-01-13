package com.tiocloud.chat.feature.home.live;

import static com.trtc.uikit.livekit.component.giftaccess.GiftSendDialog.TAG;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.SPUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Response;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMUserFullInfo;
import com.tencent.qcloud.tuicore.TUILogin;
import com.tencent.qcloud.tuicore.interfaces.TUICallback;
import com.tencent.qcloud.tuicore.util.ToastUtil;
import com.tiocloud.chat.R;
import com.tiocloud.chat.databinding.ActivityLiveListBinding;
import com.tiocloud.chat.feature.home.live.mvp.LiveContract;
import com.tiocloud.chat.feature.home.live.mvp.LivePresenter;
import com.tiocloud.chat.feature.home.news.mvp.NewsPresenter;
import com.tiocloud.chat.feature.home.user.GenerateTestUserSig;
import com.tiocloud.chat.feature.live.LiveListActivity;
import com.trtc.uikit.livekit.common.LiveIdentityGenerator;
import com.trtc.uikit.livekit.component.audiencelist.service.StringUtil;
import com.trtc.uikit.livekit.component.floatwindow.service.FloatWindowManager;
import com.trtc.uikit.livekit.component.roomlist.TUILiveListFragment;
import com.trtc.uikit.livekit.livestream.VideoLiveKit;
import com.trtc.uikit.livekit.livestream.state.RoomState;
import com.watayouxiang.androidutils.page.TioFragment;
import com.watayouxiang.androidutils.tools.TioLogger;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TaoCallback;
import com.watayouxiang.httpclient.callback.TioCallbackImpl;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.request.ActChatReq;
import com.watayouxiang.httpclient.model.request.CreateGroupReq;
import com.watayouxiang.httpclient.model.response.ActChatResp;
import com.watayouxiang.httpclient.model.response.CreateGroupResp;

import java.util.LinkedList;

public class LiveListFragment extends TioFragment implements LiveContract.View {
    private ActivityLiveListBinding binding;
    private LivePresenter presenter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.activity_live_list, container, false);
        return binding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        presenter = new LivePresenter(this);
        presenter.init();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        presenter.detachView();
    }

    private void initStartLiveView(int openflag) {
        binding.ivStart.setOnClickListener(view -> {
            if (openflag != 1) {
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
                                    VideoLiveKit.createInstance(requireContext()).startLive(TUILogin.getUserId());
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
            } else {
                ToastUtils.showShort("无直播权限");
            }
        });
    }


    private void initLiveListFragment() {
        FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();
        FragmentTransaction transaction = fragmentManager.beginTransaction();
        transaction.replace(R.id.fl_live_list, new TUILiveListFragment());
        transaction.commit();
    }

    @Override
    public void initView() {
        BarUtils.setStatusBarCustom(binding.flStatusBar);
        BarUtils.setStatusBarLightMode(requireActivity(), true);
        BarUtils.setStatusBarColor(binding.flStatusBar, Color.TRANSPARENT);
        initLiveListFragment();
    }

    @Override
    public void initLive(int openFlag) {
        initStartLiveView(openFlag);
    }
}
