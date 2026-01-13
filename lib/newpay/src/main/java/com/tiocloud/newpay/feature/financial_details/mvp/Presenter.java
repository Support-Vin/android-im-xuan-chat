package com.tiocloud.newpay.feature.financial_details.mvp;

import androidx.annotation.Nullable;

import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.request.FinancialDetailsReq;
import com.watayouxiang.httpclient.model.response.FinancialDetailsResp;

import java.util.ArrayList;
import java.util.List;

public class Presenter extends Contract.Presenter {

    private int index = 1;
    private final String type;


    public Presenter(@Nullable Contract.View view,String type) {
        super(view);
        this.type = type;
    }

    @Override
    public void refreshData() {
        index = 1;
        getWithholdList(index);
    }

    @Override
    public void loadMoreData() {
        getWithholdList(++index);
    }

    private void getWithholdList(int pageNumber) {
        this.index = pageNumber;

        FinancialDetailsReq withholdListReq = new FinancialDetailsReq(pageNumber + "", "30", type);
        withholdListReq.setCancelTag(this);
        withholdListReq.get(new TioCallback<FinancialDetailsResp>() {
            @Override
            public void onTioSuccess(FinancialDetailsResp resp) {
                List<FinancialDetailsResp.Data> list = resp.records;
                boolean firstPage = resp.isFirstPage();
                boolean lastPage = resp.isLastPage();
                List<ListModel> models = new ArrayList<>();

                for (FinancialDetailsResp.Data item : list) {
                    models.add(new ListModel(item));
                }

                if (firstPage) {
                    getView().setRefreshData(true, models);
                    if (lastPage) {
                        getView().setLoadMoreData(true, true, null);
                    }
                } else {
                    getView().setLoadMoreData(true, lastPage, models);
                }
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
                if (pageNumber <= 1) {
                    getView().setRefreshData(false, null);
                } else {
                    getView().setLoadMoreData(false, false, null);
                }
            }
        });
    }


    @Override
    public void init() {
        getView().resetUI();
        refreshData();
    }


}
