package com.tiocloud.newpay.feature.financial_details;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.blankj.utilcode.util.CollectionUtils;
import com.tiocloud.newpay.R;
import com.tiocloud.newpay.databinding.WalletFinancialDetailsActivityBinding;
import com.tiocloud.newpay.feature.financial_details.adapter.FinancialDetailsAdapter;
import com.tiocloud.newpay.feature.financial_details.mvp.Contract;
import com.tiocloud.newpay.feature.financial_details.mvp.ListModel;
import com.tiocloud.newpay.feature.financial_details.mvp.Presenter;
import com.watayouxiang.androidutils.page.MvpLightActivity;

import java.util.List;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2021/03/08
 *     desc   : 我的银行卡
 * </pre>
 */
public class FinancialDetailsActivity extends MvpLightActivity<Presenter, WalletFinancialDetailsActivityBinding> implements Contract.View {


    private FinancialDetailsAdapter listAdapter;

    public static void start(Context context) {
        Intent starter = new Intent(context, FinancialDetailsActivity.class);
        context.startActivity(starter);
    }

    public static void start(Context context, String type) {
        Intent starter = new Intent(context, FinancialDetailsActivity.class);
        starter.putExtra("type", type);
        context.startActivity(starter);
    }

    @Override
    protected int getContentViewId() {
        return R.layout.wallet_financial_details_activity;
    }

    @Override
    protected View statusBar_holder() {
        return binding.statusBar;
    }

    @Override
    protected Integer statusBar_color() {
        return Color.WHITE;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        presenter.init();
    }

    @Override
    public void onResume(int count) {
        super.onResume(count);
    }

    @Override
    public Presenter newPresenter() {
        String type = getIntent().getStringExtra("type");
        if (type != null) {
            binding.titleBar.setTitle("提现记录");
        }

        return new Presenter(this, type);
    }


    @Override
    public void resetUI() {
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        listAdapter = new FinancialDetailsAdapter(null);
        listAdapter.setOnLoadMoreListener(() -> presenter.loadMoreData(), binding.recyclerView);
        binding.recyclerView.setAdapter(listAdapter);
        binding.swipeRefreshLayout.setOnRefreshListener(() -> presenter.refreshData());
    }

    @Override
    public void setRefreshData(boolean ok, List<ListModel> models) {
        if (ok) {
            listAdapter.setNewData(models);
            if (CollectionUtils.isEmpty(models)) {
                View notDataView = getLayoutInflater().inflate(R.layout.wallet_withdraw_record_list_empty, (ViewGroup) binding.recyclerView.getParent(), false);
                listAdapter.setEmptyView(notDataView);
            }
        }
        binding.swipeRefreshLayout.setRefreshing(false);
    }

    @Override
    public void setLoadMoreData(boolean ok, boolean lastPage, List<ListModel> models) {
        if (ok) {
            if (models != null) {
                listAdapter.addData(models);
            }
            if (lastPage) {
                listAdapter.loadMoreEnd();
            } else {
                listAdapter.loadMoreComplete();
            }
        } else {
            listAdapter.loadMoreFail();
        }
    }


}
