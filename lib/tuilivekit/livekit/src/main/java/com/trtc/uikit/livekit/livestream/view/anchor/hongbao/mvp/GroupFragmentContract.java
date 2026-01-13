package com.trtc.uikit.livekit.livestream.view.anchor.hongbao.mvp;

import androidx.annotation.NonNull;

import com.trtc.uikit.livekit.livestream.view.anchor.hongbao.panel.MsgListProxy;
import com.trtc.uikit.livekit.livestream.view.anchor.hongbao.panel.TioMsg;
import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;
import com.watayouxiang.imclient.model.body.wx.WxGroupMsgResp;

import java.util.List;

/**
 * author : TaoWang
 * date : 2020-02-09
 * desc :
 */
public interface GroupFragmentContract {
    interface View extends BaseView {
        @NonNull
        String getChatLinkId();

        @NonNull
        String getGroupId();

        void resetUI();

        MsgListProxy getMsgListProxy();
    }

    abstract class Model extends BaseModel {
        public Model(boolean registerEvent) {
            super(registerEvent);
        }

        public abstract void getGroupMsgList(String chatLinkId, String startMid, DataProxy<WxGroupMsgResp> proxy);

        public abstract void convertTioGroupMsgList(List<WxGroupMsgResp.DataBean> resp, String chatlinkid, DataProxy<List<TioMsg>> proxy);

        public abstract void getTioGroupMsgList(String chatLinkId, String startMid, DataProxy<TioGroupMsgList> proxy);
    }

    abstract class Presenter extends BasePresenter<Model, View> {
        public Presenter(Model model, View view, boolean registerEvent) {
            super(model, view, registerEvent);
        }

        public abstract void init();

        public abstract void refresh();

        public abstract void loadMore();
    }
}
