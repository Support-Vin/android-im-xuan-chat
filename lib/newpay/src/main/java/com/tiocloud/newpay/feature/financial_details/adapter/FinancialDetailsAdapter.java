package com.tiocloud.newpay.feature.financial_details.adapter;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tiocloud.newpay.R;
import com.tiocloud.newpay.feature.financial_details.mvp.ListModel;
import com.tiocloud.newpay.feature.withdraw_record.adapter.NormalItem;
import com.watayouxiang.httpclient.model.response.FinancialDetailsResp;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class FinancialDetailsAdapter extends BaseMultiItemQuickAdapter<ListModel, BaseViewHolder> {
    @SuppressLint("SimpleDateFormat")
    private final SimpleDateFormat format = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");

    public FinancialDetailsAdapter(List<ListModel> data) {
        super(data);
        addItemType(0, R.layout.wallet_financial_details_item);
    }


    @Override
    protected void convert(BaseViewHolder helper, ListModel item) {
        int itemType = item.getItemType();

        FinancialDetailsResp.Data normalItem = item.data;
        convertRedItem(helper, normalItem);

    }

    private void convertRedItem(BaseViewHolder helper, FinancialDetailsResp.Data data) {
        TextView title = helper.getView(R.id.tv_title);
        TextView time = helper.getView(R.id.tv_time);
        TextView amount = helper.getView(R.id.tv_money);

        time.setText(format.format(new Date(Long.parseLong(data.createTime))));
        title.setText(data.refTypeName);
        amount.setText(data.amount);
        if (data.amount.contains("-")) {
            amount.setTextColor(Color.parseColor("#009FE8"));
        } else {
            amount.setTextColor(Color.parseColor("#D7000F"));
        }

    }

}
