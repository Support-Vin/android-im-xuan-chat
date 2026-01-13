package com.watayouxiang.wallet.feature.recharge;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.blankj.utilcode.util.BarUtils;
import com.watayouxiang.androidutils.page.TioActivity;
import com.watayouxiang.wallet.R;
import com.watayouxiang.wallet.databinding.WalletRechargeNewActivityBinding;
import com.watayouxiang.wallet.feature.recharge.mvp.Contract;
import com.watayouxiang.wallet.feature.recharge.mvp.Presenter;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/04
 *     desc   : 充值
 * </pre>
 */
public class RechargeActivity extends TioActivity implements Contract.View {

    private Presenter presenter;
    private WalletRechargeNewActivityBinding binding;

    public static void start(Context context) {
        Intent starter = new Intent(context, RechargeActivity.class);
        context.startActivity(starter);
    }

    @Override
    protected Integer background_color() {
        return Color.parseColor("#F8F8F8");
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.wallet_recharge_new_activity);
        presenter = new Presenter(this);
        presenter.init();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        presenter.detachView();
    }


    @Override
    public void changeViewUi(int index) {
        binding.tvRecharge10.setBackgroundResource(R.drawable.wallet_price_nuselect_bg);
        binding.tvRecharge10.setTextColor(Color.parseColor("#D7000F"));
        binding.tvRecharge20.setBackgroundResource(R.drawable.wallet_price_nuselect_bg);
        binding.tvRecharge20.setTextColor(Color.parseColor("#D7000F"));
        binding.tvRecharge50.setBackgroundResource(R.drawable.wallet_price_nuselect_bg);
        binding.tvRecharge50.setTextColor(Color.parseColor("#D7000F"));
        binding.tvRecharge100.setBackgroundResource(R.drawable.wallet_price_nuselect_bg);
        binding.tvRecharge100.setTextColor(Color.parseColor("#D7000F"));
        binding.tvRecharge200.setBackgroundResource(R.drawable.wallet_price_nuselect_bg);
        binding.tvRecharge200.setTextColor(Color.parseColor("#D7000F"));
        binding.tvRecharge500.setBackgroundResource(R.drawable.wallet_price_nuselect_bg);
        binding.tvRecharge500.setTextColor(Color.parseColor("#D7000F"));
        switch (index) {
            case 0:
                binding.tvRecharge10.setBackgroundResource(R.drawable.wallet_price_select_bg);
                binding.tvRecharge10.setTextColor(Color.WHITE);
                binding.tvAmount.setText("合计：10.00元");
                break;
            case 1:
                binding.tvRecharge20.setBackgroundResource(R.drawable.wallet_price_select_bg);
                binding.tvRecharge20.setTextColor(Color.WHITE);
                binding.tvAmount.setText("合计：20.00元");
                break;
            case 2:
                binding.tvRecharge50.setBackgroundResource(R.drawable.wallet_price_select_bg);
                binding.tvRecharge50.setTextColor(Color.WHITE);
                binding.tvAmount.setText("合计：50.00元");
                break;
            case 3:
                binding.tvRecharge100.setBackgroundResource(R.drawable.wallet_price_select_bg);
                binding.tvRecharge100.setTextColor(Color.WHITE);
                binding.tvAmount.setText("合计：100元");
                break;
            case 4:
                binding.tvRecharge200.setBackgroundResource(R.drawable.wallet_price_select_bg);
                binding.tvRecharge200.setTextColor(Color.WHITE);
                binding.tvAmount.setText("合计：200元");
                break;
            case 5:
                binding.tvRecharge500.setBackgroundResource(R.drawable.wallet_price_select_bg);
                binding.tvRecharge500.setTextColor(Color.WHITE);
                binding.tvAmount.setText("合计：500元");
                break;
        }

    }

    @Override
    public void resetUI() {
        BarUtils.setStatusBarLightMode(this, true);
        BarUtils.setStatusBarColor(binding.statusBar, Color.WHITE);
        BarUtils.setStatusBarCustom(binding.statusBar);
        binding.tvRecharge10.setOnClickListener(v -> presenter.select(0));
        binding.tvRecharge20.setOnClickListener(v -> presenter.select(1));
        binding.tvRecharge50.setOnClickListener(v -> presenter.select(2));
        binding.tvRecharge100.setOnClickListener(v -> presenter.select(3));
        binding.tvRecharge200.setOnClickListener(v -> presenter.select(4));
        binding.tvRecharge500.setOnClickListener(v -> presenter.select(5));
    }
}
