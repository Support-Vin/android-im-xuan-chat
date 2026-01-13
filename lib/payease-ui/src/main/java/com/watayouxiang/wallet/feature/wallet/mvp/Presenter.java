package com.watayouxiang.wallet.feature.wallet.mvp;


import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.response.PayGetWalletInfoResp;

public class Presenter extends Contract.Presenter {


    public Presenter(Contract.View view) {
        super(new Model(), view, false);
    }

    @Override
    public void init() {
        getView().resetUI();
        getWalletInfo();
    }

    @Override
    public void getWalletInfo() {
        getModel().getWalletInfo().get(new TioCallback<PayGetWalletInfoResp>() {
            @Override
            public void onTioSuccess(PayGetWalletInfoResp payGetWalletInfoResp) {
                getView().updateUI(payGetWalletInfoResp);
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
    }

}
