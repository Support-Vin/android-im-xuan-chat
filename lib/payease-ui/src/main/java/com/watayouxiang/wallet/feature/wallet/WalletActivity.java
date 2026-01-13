package com.watayouxiang.wallet.feature.wallet;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.watayouxiang.androidutils.page.BindingDarkActivity;
import com.watayouxiang.androidutils.utils.ClickUtils;
import com.watayouxiang.httpclient.model.response.PayGetWalletInfoResp;
import com.watayouxiang.wallet.R;
import com.watayouxiang.wallet.databinding.WalletWalletActivityBinding;
import com.watayouxiang.wallet.feature.account.AccountActivity;
import com.watayouxiang.wallet.feature.bill.BillActivity;
import com.watayouxiang.wallet.feature.recharge.RechargeActivity;
import com.watayouxiang.wallet.feature.redpacket.RedPacketActivity;
import com.watayouxiang.wallet.feature.wallet.mvp.Contract;
import com.watayouxiang.wallet.feature.wallet.mvp.Presenter;
import com.watayouxiang.wallet.feature.withdraw.WithdrawActivity;

import java.util.Locale;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/10/28
 *     desc   : 钱包主页
 * </pre>
 */
public class WalletActivity extends BindingDarkActivity<WalletWalletActivityBinding> implements Contract.View {

    private Presenter presenter;

    public static void start(Activity activity) {
    }

    @Override
    protected Boolean statusBar_lightMode() {
        return true;
    }

    @NonNull
    @Override
    protected View statusBar_holder() {
        return binding.statusBar;
    }


    @Override
    public Integer statusBar_color() {
        return Color.WHITE;
    }


    @Override
    protected int getContentViewId() {
        return R.layout.wallet_wallet_activity;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding.setView(this);
        presenter = new Presenter(this);
        presenter.init();
    }

    @Override
    public void onResume(int count) {
        super.onResume(count);
        if (count > 1) {
            presenter.getWalletInfo();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        presenter.detachView();
    }

    // 金额显隐
    public void clickEye(View v) {

    }

    // 提现
    public void clickWithdraw(View v) {
        if (ClickUtils.isViewSingleClick(v))
            WithdrawActivity.start(this);
    }

    // 充值
    public void clickRecharge(View v) {
        if (ClickUtils.isViewSingleClick(v))
            RechargeActivity.start(this);
    }

    // 账号信息
    public void clickAccountDetail(View v) {
        if (ClickUtils.isViewSingleClick(v))
            AccountActivity.start(this);
    }

    // 钱包明细
    public void clickWalletDetail(View v) {
        if (ClickUtils.isViewSingleClick(v))
            BillActivity.start(this);
    }

    // 红包记录
    public void clickRedPaperRecord(View v) {
        if (ClickUtils.isViewSingleClick(v))
            RedPacketActivity.start(this);
    }

    // 银行卡
    public void clickBank(View v) {

    }

    // 安全设置
    public void clickSafe(View v) {

    }

    // 帮助中心
    public void clickHelp(View v) {
        // TODO: 11/18/20
    }

    @Override
    public void resetUI() {
        // 底部文字
        binding.tvBottomInfo.setText(String.format(Locale.getDefault(), "本服务由%s提供", "首信易支付"));
        // 余额显示隐藏处理
        // 隐藏帮助中心
        binding.rlHelp.setVisibility(View.GONE);
    }

    @Override
    public void updateUI(PayGetWalletInfoResp resp) {

    }


}
