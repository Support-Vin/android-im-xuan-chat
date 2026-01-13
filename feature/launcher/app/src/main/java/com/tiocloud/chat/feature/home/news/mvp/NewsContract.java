package com.tiocloud.chat.feature.home.news.mvp;

import android.app.Activity;

import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;
import com.watayouxiang.httpclient.model.request.BannerCurrReq;
import com.watayouxiang.httpclient.model.request.NewsTypeDataReq;
import com.watayouxiang.httpclient.model.response.NewsTypeDataResp;
import com.watayouxiang.httpclient.model.request.NewsTypeReq;
import com.watayouxiang.httpclient.model.response.NewsTypeResp;
import com.watayouxiang.httpclient.model.response.BannerCurrResp;

import java.util.List;

public interface NewsContract {

    interface View extends BaseView {

        Activity getActivity();

        void initUI();

        void upgradeBanner(List<BannerCurrResp.BannerNews> bannerNewsList);

        void upgradeNewsType(List<NewsTypeResp> newsTypeList);

        void setRefreshData(boolean ok, List<DataModel> data);

        void setLoadMoreData(boolean ok, boolean lastPage, List<DataModel> data);

    }

    abstract class Model extends BaseModel {

        public abstract NewsTypeReq getNewsTypeReq();

        public abstract BannerCurrReq getBannerNewsList();

        public abstract NewsTypeDataReq getNewsTypeDataReq(int type, int size, int current);

    }

    abstract class Presenter extends BasePresenter<Model, View> {

        public Presenter(Model model, View view) {
            super(model, view);
        }

        public abstract void init();

        public abstract void updateUIData();

        public abstract void selectedTab(int position);

        public abstract String getCurrentTabName();

        public abstract void refreshData();

        public abstract void loadMoreData();
    }

}
