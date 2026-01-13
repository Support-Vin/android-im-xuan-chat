package com.tiocloud.chat.feature.session.common.mvp;

import androidx.annotation.NonNull;

import com.tiocloud.chat.feature.session.common.SessionActivity;
import com.tiocloud.chat.feature.session.common.panel.MsgInputPanel;
import com.tiocloud.chat.feature.session.common.proxy.MsgListProxy;
import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;

public interface SessionFragmentContract {
    interface View extends BaseView {
        @NonNull
        CharSequence getChatLinkId();

        @NonNull
        SessionActivity getSessionActivity();

        MsgInputPanel getInputPanel();

        MsgListProxy getMsgListProxy();

        void onMessage(String message);
    }

    abstract class Model extends BaseModel {
        public Model(boolean registerEvent) {
            super(registerEvent);
        }
    }

    abstract class Presenter extends BasePresenter<Model, View> {
        public Presenter(Model model, View view, boolean registerEvent) {
            super(model, view, registerEvent);
        }

        public abstract void initMessage(String groupId);
    }
}
