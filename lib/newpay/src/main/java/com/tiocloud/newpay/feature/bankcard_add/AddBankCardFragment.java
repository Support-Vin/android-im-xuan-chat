package com.tiocloud.newpay.feature.bankcard_add;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;

import androidx.annotation.Nullable;
import androidx.databinding.ObservableField;

import com.qmuiteam.qmui.skin.QMUISkinManager;
import com.qmuiteam.qmui.util.QMUIDisplayHelper;
import com.qmuiteam.qmui.widget.popup.QMUIPopup;
import com.qmuiteam.qmui.widget.popup.QMUIPopups;
import com.tiocloud.newpay.R;
import com.tiocloud.newpay.databinding.WalletAddBankcardFragmentBinding;
import com.watayouxiang.androidutils.page.MvpFragment;
import com.watayouxiang.androidutils.utils.ClickUtils;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.androidutils.widget.dialog.confirm.EasyConfirmDialog;
import com.watayouxiang.androidutils.widget.dialog.confirm.TioConfirmDialog;
import com.watayouxiang.httpclient.model.response.PayBankTypeListResp;
import com.watayouxiang.httpclient.model.response.PayBindCardConfirmResp;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2021/03/09
 *     desc   : 添加银行卡 fragment
 * </pre>
 */
public class AddBankCardFragment extends MvpFragment<AddBankCardFPresenter, WalletAddBankcardFragmentBinding> implements AddBankCardFContract.View {

    private boolean isCreditCard = false;
    private String bankId;
    private QMUIPopup bankListPopup;

    public static AddBankCardFragment getInstance() {
        AddBankCardFragment fragment = new AddBankCardFragment();
        Bundle bundle = new Bundle();
        fragment.setArguments(bundle);
        return fragment;
    }

    @Override
    public AddBankCardFPresenter newPresenter() {
        return new AddBankCardFPresenter(this);
    }

    @Override
    protected int getContentViewId() {
        return R.layout.wallet_add_bankcard_fragment;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        binding.setData(this);
        presenter.init();

    }

    // 下一步
    public void onClick_next(View view) {
        if (!ClickUtils.isViewSingleClick(view)) return;
        String bankType = !isCreditCard ? "1" : "2";
        String bankId = this.bankId;
        String bankBranch = Objects.requireNonNull(binding.etOpeningBankBranch.getText()).toString().trim();
        String bankAccount = Objects.requireNonNull(binding.etBankNumber.getText()).toString().trim();
        String bankField = Objects.requireNonNull(binding.etBankField.getText()).toString().trim();
        String remark = Objects.requireNonNull(binding.etRemark.getText()).toString().trim();
        presenter.reqBindCard("3", "0", bankBranch, bankAccount, bankField, remark);
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void resetUI() {
        presenter.initPopup(!isCreditCard ? "1" : "2");

        binding.etOpeningBank.setOnClickListener(v -> {
            if (bankListPopup != null) {
                bankListPopup.show(v);
            } else {
                TioToast.showShort("无可选银行");
            }
        });
    }

    @Override
    public void onCodeTimerRunning(int second) {

    }

    @Override
    public void onCodeTimerStop() {

    }

    @Override
    public void showErrorDialog(String msg) {
        if (TextUtils.isEmpty(msg)) {
            msg = "银行卡信息有误，或卡已失效。请核对确认后再试！";
        }
        new EasyConfirmDialog.Builder(getTioActivity())
                .setMessage(msg)
                .setOnConfirmListener((view, dialog) -> dialog.dismiss())
                .build()
                .show();
    }

    @Override
    public void reqBindCardSuccess() {
        new EasyConfirmDialog.Builder(getTioActivity())
                .setMessage("添加成功")
                .setOnConfirmListener((view, dialog) -> {
                    dialog.dismiss();
                    finish();
                })
                .build()
                .show();
    }

    @Override
    public void resetPopup(PayBankTypeListResp payBankTypeListResp) {
        Context context = Objects.requireNonNull(this.getContext());
        ArrayList<String> data = new ArrayList<>();
        for (PayBankTypeListResp.Data o : payBankTypeListResp) {
            data.add(o.bankName);
        }
        if (!data.isEmpty()) {
            bankListPopup = QMUIPopups.listPopup(context,
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            QMUIDisplayHelper.dp2px(context, 200),
                            new ArrayAdapter<>(context, R.layout.tio_simple_list_item, data),
                            (adapterView, view, position, id) -> {
                                bankId = String.valueOf(payBankTypeListResp.get(position).id);
                                binding.etOpeningBank.setText(payBankTypeListResp.get(position).bankName);
                                bankListPopup.dismiss();
                            })
                    // 配置
                    .radius(QMUIDisplayHelper.dp2px(context, 4))
                    .animStyle(QMUIPopup.ANIM_GROW_FROM_CENTER)
                    .preferredDirection(QMUIPopup.DIRECTION_BOTTOM)
                    .shadow(true)
                    .arrow(false)
                    .skinManager(QMUISkinManager.defaultInstance(context))
                    .onDismiss(() -> {

                    });
        } else {
            bankListPopup = null;
        }
    }
}
