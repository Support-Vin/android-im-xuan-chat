package com.tiocloud.chat.feature.session.common.mvp;

import com.lzy.okgo.model.Response;
import com.tiocloud.chat.feature.session.common.proxy.MsgListProxy;
import com.tiocloud.session.event.AgreeJoinGroupEvent;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TaoCallback;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.request.GroupInfoReq;
import com.watayouxiang.httpclient.model.response.GroupInfoResp;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class SessionFragmentPresenter extends SessionFragmentContract.Presenter {
    public SessionFragmentPresenter(SessionFragmentContract.View view) {
        super(new SessionFragmentModel(), view, true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAgreeJoinGroupEvent(AgreeJoinGroupEvent event) {
        String mid = event.mid;
        if (mid == null) return;
        MsgListProxy proxy = getView().getMsgListProxy();
        proxy.handleApplyMsg(mid);
    }

    @Override
    public void initMessage(String groupId) {
        GroupInfoReq groupInfoReq = new GroupInfoReq("1", groupId);
        TioHttpClient.get(this, groupInfoReq, new TaoCallback<BaseResp<GroupInfoResp>>() {
            @Override
            public void onSuccess(Response<BaseResp<GroupInfoResp>> response) {
                GroupInfoResp data = response.body().getData();
                if (data != null) {
                    getView().onMessage(data.group.notice);
                }
            }
        });
    }
}
