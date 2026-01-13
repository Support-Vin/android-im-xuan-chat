package com.tiocloud.chat.feature.home.live.mvp;

import android.net.Uri;
import android.util.Log;

import com.blankj.utilcode.util.StringUtils;
import com.tencent.imsdk.v2.V2TIMCallback;
import com.tencent.imsdk.v2.V2TIMManager;
import com.tencent.imsdk.v2.V2TIMUserFullInfo;
import com.tencent.qcloud.tuicore.TUILogin;
import com.tencent.qcloud.tuicore.interfaces.TUICallback;
import com.tiocloud.chat.feature.home.user.GenerateTestUserSig;
import com.watayouxiang.androidutils.tools.TioLogger;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.response.UserCurrResp;

public class LivePresenter extends LiveContract.Presenter {
    public LivePresenter(LiveContract.View view) {
        super(view);
    }

    @Override
    public void init() {
        getView().initView();
        getModel().getUserCurrReq().get(new TioCallback<UserCurrResp>() {
            @Override
            public void onTioSuccess(UserCurrResp resp) {
                Uri uri = Uri.parse(StringUtils.null2Length0(resp.avatar));
                TUILogin.login(TUILogin.getAppContext(),
                        GenerateTestUserSig.SDKAPPID,     // 请替换为步骤一取到的 SDKAppID
                        String.valueOf(resp.id),        // 请替换为您的 UserID
                        GenerateTestUserSig.genTestUserSig(String.valueOf(resp.id)),  // 您可以在控制台中计算一个 UserSig 并填在这个位置
                        new TUICallback() {
                            @Override
                            public void onSuccess() {
                                TioLogger.i("login success");
                                V2TIMUserFullInfo v2TIMUserFullInfo = new V2TIMUserFullInfo();
                                v2TIMUserFullInfo.setNickname(resp.nick);
                                v2TIMUserFullInfo.setFaceUrl(uri.toString());

                                V2TIMManager.getInstance().setSelfInfo(v2TIMUserFullInfo, new V2TIMCallback() {
                                    @Override
                                    public void onSuccess() {

                                    }

                                    @Override
                                    public void onError(int code, String message) {

                                    }
                                });
                                getView().initLive(resp.openflag);
                            }

                            @Override
                            public void onError(int errorCode, String errorMessage) {
                                TioLogger.e("login failed, errorCode:" + errorCode + " msg:" + errorMessage);
                            }
                        });
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
    }
}
