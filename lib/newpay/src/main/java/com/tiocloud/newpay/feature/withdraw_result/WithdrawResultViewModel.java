package com.tiocloud.newpay.feature.withdraw_result;

import androidx.lifecycle.ViewModel;

import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.request.PayWithholdQueryReq;
import com.watayouxiang.httpclient.model.response.PayWithholdQueryResp;
import com.watayouxiang.httpclient.preferences.HttpCache;

import java.math.BigDecimal;
import java.util.Locale;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/27
 *     desc   :
 * </pre>
 */
public class WithdrawResultViewModel extends ViewModel {

    private WithdrawResult withdrawResult;

    public void getWithholdQuery(String serialNumber, WithdrawResultActivity activity) {
        PayWithholdQueryReq withholdQueryReq = new PayWithholdQueryReq(serialNumber);
        withholdQueryReq.setCancelTag(this);
        withholdQueryReq.get(new TioCallback<PayWithholdQueryResp>() {
            @Override
            public void onTioSuccess(PayWithholdQueryResp resp) {
                processWithholdQuery(resp, activity);
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
    }

    private void processWithholdQuery(PayWithholdQueryResp resp, WithdrawResultActivity activity) {
        try {
            String amount = resp.getPayAmount();
            String fee = String.valueOf(new BigDecimal(resp.getAmount()).subtract(new BigDecimal(resp.getPayAmount())));
            String bankIcon = HttpCache.getResUrl(resp.getBankicon());
            String bankInfo = String.format(Locale.getDefault(), "%s(%s)", resp.getBankName(), getBankCardNo(resp.getBankAccount()));

            this.withdrawResult = new WithdrawResult(amount, bankInfo, bankIcon, fee);

            WithdrawFragment fragment = new WithdrawFragment();
            activity.replaceFragment(fragment);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String getBankCardNo(String bankcardnumber) {
        if (bankcardnumber != null && bankcardnumber.length() >= 4) {
            return bankcardnumber.substring(bankcardnumber.length() - 4);
        }
        return "";
    }

    @Override
    protected void onCleared() {
        super.onCleared();
        TioHttpClient.cancel(this);
    }

    public WithdrawResult getWithdrawResult() {
        return withdrawResult;
    }
}
