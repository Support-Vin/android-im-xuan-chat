package com.tiocloud.chat.feature.home.live.mvp;

import com.lzy.okgo.cache.CacheMode;
import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;
import com.watayouxiang.httpclient.model.request.UserCurrReq;

import java.util.List;

/**
 * author : TaoWang
 * date : 2020-02-18
 * desc :
 */
public interface LiveContract {

    interface View extends BaseView {

        void initView();

        void initLive(int openFlag);

    }

    class Model extends BaseModel {

        public UserCurrReq getUserCurrReq() {
            UserCurrReq userCurrReq = new UserCurrReq();
            userCurrReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
            userCurrReq.setCancelTag(this);
            return userCurrReq;
        }


    }

    abstract class Presenter extends BasePresenter<Model, View> {

        public Presenter(View view) {
            super(new Model(), view, false);
        }

        public abstract void init();
    }
}
