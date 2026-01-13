package com.tiocloud.chat.feature.home.user;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.tiocloud.account.TioAccount;
import com.tiocloud.account.feature.account.AccountActivity;
import com.tiocloud.chat.R;
import com.tiocloud.chat.databinding.TioUserFragmentBinding;
import com.tiocloud.chat.feature.curr.detail.CurrDetailActivity;
import com.tiocloud.chat.feature.home.user.mvp.UserContract;
import com.tiocloud.chat.feature.home.user.mvp.UserPresenter;
import com.tiocloud.chat.feature.settings.SettingsActivity;
import com.tiocloud.chat.feature.signin.SignInActivity;
import com.tiocloud.chat.feature.team.TeamActivity;
import com.tiocloud.chat.util.StringUtil;
import com.tiocloud.common.ModuleConfig;
import com.tiocloud.commonwallet.TioWallet;
import com.watayouxiang.androidutils.listener.OnSingleClickListener;
import com.watayouxiang.androidutils.page.TioFragment;
import com.watayouxiang.androidutils.utils.ClickUtils;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.model.response.PayGetWalletInfoResp;
import com.watayouxiang.httpclient.model.response.UserCurrResp;
import com.watayouxiang.qrcode.feature.qrcode_my.MyQRCodeActivity;


/**
 * author : TaoWang
 * date : 2020-02-03
 * desc :
 */
public class UserFragment extends TioFragment implements UserContract.View {

    private UserPresenter presenter;
    private TioUserFragmentBinding binding;


    @Override
    public void initUI() {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
//            WindowManager.LayoutParams params = getWindow().getAttributes();
//            params.layoutInDisplayCutoutMode =
//                    WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
//            getWindow().setAttributes(params);
//        }
//        setStatusBarCustom(binding.flStatusBar);
        binding.rlMyPolicies.setOnClickListener(v -> presenter.openNPIAEI(getActivity()));
        binding.rlAnnouncements.setOnClickListener(v -> presenter.openAnnouncement(getActivity()));
        binding.rlPartyPath.setOnClickListener(v -> presenter.openPartyWay(getActivity()));
        binding.rlPartyGovRegs.setOnClickListener(v -> presenter.openPartyPolicy(getActivity()));
        binding.tvName.setText("");
        binding.tvEmail.setText("");
        binding.rlSign.setOnClickListener(v -> SignInActivity.start(getActivity()));
        binding.rlMyTeam.setOnClickListener(v -> TeamActivity.start(getActivity()));
        binding.rlSettings.setOnClickListener(v -> SettingsActivity.start(getActivity()));
        binding.rlModifyInfo.setOnClickListener(v -> CurrDetailActivity.start(getActivity()));
        binding.hivAvatar.setOnClickListener(v -> CurrDetailActivity.start(getActivity()));
        binding.tvBalanceDetail.setOnClickListener(v -> TioWallet.getWallet().FinancialDetailsActivity_start(getActivity()));
        binding.tvBalanceCashier.setOnClickListener(v -> TioWallet.getWallet().WalletActivity_start(getActivity()));
        if (ModuleConfig.ENABLE_WALLET) {
            binding.rlWallet.setVisibility(View.VISIBLE);
            binding.rlWallet.setOnClickListener(new OnSingleClickListener() {
                @Override
                public void onSingleClick(View view) {
                    TioWallet.getWallet().WalletActivity_start(getActivity());
                }
            });
            if (ModuleConfig.DEBUG) {
                binding.rlWallet.setOnLongClickListener(v -> {
                    TioWallet.getWallet().OpenWalletActivity_start(getActivity());
                    return true;
                });
            }
        } else {
            binding.rlWallet.setVisibility(View.GONE);
        }
        if (ModuleConfig.ENABLE_QR_CODE) {
            binding.ivQrcode.setVisibility(View.VISIBLE);
            binding.ivQrcode.setOnClickListener(v -> {
                if (ClickUtils.isViewSingleClick(v))
                    MyQRCodeActivity.start(getActivity());
            });
        } else {
            binding.ivQrcode.setVisibility(View.GONE);
        }
        binding.rlAccount.setOnClickListener(v -> AccountActivity.start(getActivity()));
    }

    @Override
    public void updateUI(UserCurrResp resp) {
        binding.tvName.setText(StringUtil.nonNull(resp.nick));
        binding.tvEmail.setText(String.format("我的邀请码： %s", resp.invitecode));
        binding.tvInviteCode.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) requireActivity().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("label", resp.invitecode);
            clipboard.setPrimaryClip(clip);
            TioToast.showShort("复制成功");
        });
        binding.hivAvatar.load_tioAvatar(resp.avatar);
        // 检测是否绑定手机
        TioAccount.checkIsBindPhone(resp);
    }

    @SuppressLint("DefaultLocale")
    @Override
    public void updateBalance(PayGetWalletInfoResp balance) {
        binding.tvBalance.setText(String.format("%.2f", balance.allAmount));
        binding.tvBalanceWithdraw.setText(String.format("%.2f", balance.allAmount));
        binding.tvBalanceFund.setText(String.format("%.2f", balance.score));
        binding.tvBalanceBonus.setText(String.format("%.2f", balance.bonus));
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.tio_user_fragment, container, false);
        return binding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        presenter = new UserPresenter(this);
        presenter.init();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        presenter.detachView();
    }

    public void onRefresh() {
        if (presenter != null) {
            presenter.updateUIData();
        }
    }
}
