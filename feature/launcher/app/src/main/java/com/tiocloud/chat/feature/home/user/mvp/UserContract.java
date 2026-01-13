package com.tiocloud.chat.feature.home.user.mvp;

import android.app.Activity;

import com.watayouxiang.httpclient.model.request.NewsCurrReq;
import com.watayouxiang.httpclient.model.request.PayGetWalletInfoReq;
import com.watayouxiang.httpclient.model.request.UserCurrReq;
import com.watayouxiang.httpclient.model.response.PayGetWalletInfoResp;
import com.watayouxiang.httpclient.model.response.UserCurrResp;
import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;

/**
 * author : TaoWang
 * date : 2020-02-19
 * desc :
 */
public interface UserContract {
    interface View extends BaseView {
        Activity getActivity();

        void initUI();

        void updateUI(UserCurrResp userCurrResp);

        void updateBalance(PayGetWalletInfoResp balance);
    }

    abstract class Model extends BaseModel {

        public abstract PayGetWalletInfoReq getUserBalanceReq();

        public abstract UserCurrReq getUserCurrReq();

        public abstract NewsCurrReq getNewsCurrReq(int type);
    }

    abstract class Presenter extends BasePresenter<Model, View> {
        public Presenter(Model model, View view) {
            super(model, view);
        }

        public abstract void init();

        public abstract void updateUIData();
    }
}
