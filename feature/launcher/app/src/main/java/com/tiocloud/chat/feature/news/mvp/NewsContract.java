package com.tiocloud.chat.feature.news.mvp;


import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;

import java.util.List;

public interface NewsContract {


    interface View extends BaseView {
        void initView();


        void setRefreshData(boolean ok, List<NewsModel> data);

        void setLoadMoreData(boolean ok, boolean lastPage, List<NewsModel> data);

    }


    abstract class Presenter extends BasePresenter<BaseModel, View> {
        public Presenter(BaseModel model, View view) {
            super(model, view, false);
        }

        public abstract void init();

        public abstract void refreshData();

        public abstract void loadMoreData();

    }
}
