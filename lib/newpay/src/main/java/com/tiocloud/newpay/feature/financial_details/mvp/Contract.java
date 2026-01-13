package com.tiocloud.newpay.feature.financial_details.mvp;

import androidx.annotation.Nullable;

import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;
import com.watayouxiang.httpclient.model.response.FinancialDetailsResp;

import java.util.List;


public interface Contract {


    interface View extends BaseView {

        void resetUI();


        void setRefreshData(boolean ok, List<ListModel> data);

        void setLoadMoreData(boolean ok, boolean lastPage, List<ListModel> data);

    }


    abstract class Presenter extends BasePresenter<BaseModel, View> {

        public Presenter(@Nullable View view) {
            super(null, view, false);
        }

        public abstract void refreshData();

        public abstract void loadMoreData();

        public abstract void init();
    }
}
