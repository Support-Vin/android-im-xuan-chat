package com.tiocloud.newpay.feature.financial_details.mvp;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.watayouxiang.httpclient.model.response.FinancialDetailsResp;

public class ListModel implements MultiItemEntity {

    public final FinancialDetailsResp.Data data;

    public ListModel(FinancialDetailsResp.Data data) {
        this.data = data;
    }

    @Override
    public int getItemType() {
        return 0;
    }
}
