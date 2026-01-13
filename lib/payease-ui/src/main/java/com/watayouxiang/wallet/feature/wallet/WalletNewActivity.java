package com.watayouxiang.wallet.feature.wallet;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.blankj.utilcode.util.BarUtils;
import com.watayouxiang.androidutils.page.TioActivity;
import com.watayouxiang.httpclient.model.response.PayGetWalletInfoResp;
import com.watayouxiang.wallet.R;
import com.watayouxiang.wallet.databinding.WalletWalletNewActivityBinding;
import com.watayouxiang.wallet.feature.recharge.RechargeActivity;
import com.watayouxiang.wallet.feature.wallet.mvp.Presenter;
import com.watayouxiang.wallet.feature.wallet.mvp.Contract;
import com.watayouxiang.wallet.feature.withdraw.WithdrawActivity;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/10/28
 *     desc   : 钱包主页
 * </pre>
 */
public class WalletNewActivity extends TioActivity implements Contract.View {

    private WalletWalletNewActivityBinding binding;
    private Presenter presenter;

    public static void start(Activity activity) {
        Intent starter = new Intent(activity, WalletNewActivity.class);
        activity.startActivity(starter);
    }


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.wallet_wallet_new_activity);
        presenter = new Presenter(this);
        presenter.init();
    }

    @Override
    public void onResume(int count) {
        super.onResume(count);

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override
    public void resetUI() {
        BarUtils.setStatusBarLightMode(this, true);
        BarUtils.setStatusBarColor(binding.statusBar, Color.WHITE);
        BarUtils.setStatusBarCustom(binding.statusBar);
        binding.btnRecharge.setOnClickListener(v -> RechargeActivity.start(this));
        binding.btnWithdraw.setOnClickListener(v -> WithdrawActivity.start(this));
    }

    @Override
    public void updateUI(PayGetWalletInfoResp resp) {
        binding.tvMoney.setText("￥" + resp.allAmount);
    }
}
