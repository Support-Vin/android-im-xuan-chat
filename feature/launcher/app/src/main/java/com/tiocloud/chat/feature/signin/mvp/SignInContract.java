package com.tiocloud.chat.feature.signin.mvp;

import android.app.Activity;

import com.lzy.okgo.cache.CacheMode;
import com.tiocloud.chat.feature.signin.adapter.SignInDayAdapter;
import com.tiocloud.chat.feature.signin.adapter.SignInNewsAdapter;
import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;
import com.watayouxiang.httpclient.model.request.BannerCurrReq;
import com.watayouxiang.httpclient.model.request.SigInDateListReq;
import com.watayouxiang.httpclient.model.request.SigInReq;
import com.watayouxiang.httpclient.model.response.BannerCurrResp;

import java.util.List;
import java.util.Map;

/**
 * author : TaoWang
 * date : 2020-02-19
 * desc :
 */
public interface SignInContract {

    interface View extends BaseView {

        Activity getActivity();

        void initUI();

        void upgradeSignInDayCount(int count);

        void upgradeSignAmount(double amount);

        void updataReward(List<String> listD);

        void upgradeBanner(String url);
    }

    abstract class Model extends BaseModel {
        public abstract SigInDateListReq getSiginDateListReq();

        public abstract BannerCurrReq getBannerCurrReq();

        public abstract SigInReq getSiginReq();
    }

    abstract class Presenter extends BasePresenter<Model, View> {

        public Presenter(Model model, View view) {
            super(model, view);
        }

        public abstract void init();

        public abstract void sigInCurr();

    }
}
