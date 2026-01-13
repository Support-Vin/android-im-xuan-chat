package com.tiocloud.chat.feature.home.user.mvp;

import android.content.Context;

import com.lzy.okgo.model.Response;
import com.tiocloud.chat.feature.news.TioNewsActivity;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TaoCallback;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.callback.TioCallbackImpl;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.request.UpdatSearchFlagReq;
import com.watayouxiang.httpclient.model.request.UpdateValidReq;
import com.watayouxiang.httpclient.model.response.PayGetWalletInfoResp;
import com.watayouxiang.httpclient.model.response.UserCurrResp;
import com.watayouxiang.androidutils.widget.TioToast;

import java.util.Locale;

/**
 * author : TaoWang
 * date : 2020-02-19
 * desc :
 */
public class UserPresenter extends UserContract.Presenter {


    public UserPresenter(UserContract.View view) {
        super(new UserModel(), view);
    }

    private String getHtml(String content) {
        return String.format(Locale.US,
                "<html><head>" +
                        "<meta name='viewport' content='width=device-width,initial-scale=1'/>" +
                        "<style>img{max-width:100%%;height:auto;} " +
                        "body{font-family:-apple-system,Roboto,'Helvetica Neue',Helvetica,Arial,sans-serif;" +
                        "padding:0 0 15px 0;font-size:17px;line-height:1.6;}</style>" +
                        "</head><body>%s</body></html>", content);
    }

    public void openAnnouncement(Context context) {
        TioNewsActivity.start(context, 1, "公告公示");
//        getModel().getNewsCurrReq(1).get(new TioCallback<NewsCurrResp>() {
//
//            @Override
//            public void onTioSuccess(NewsCurrResp newsCurrResp) {
//                if (!newsCurrResp.getAllNewsList().isEmpty()) {
//                    TioBrowserActivity.start(context, getHtml(newsCurrResp.getAllNewsList().get(0).html), "公告公示", true);
//                } else {
//                    TioToast.showShort("暂无数据");
//                }
//            }
//
//            @Override
//            public void onTioError(String msg) {
//                TioToast.showShort("暂无数据");
//            }
//        });
    }


    // 1公告公示 2党政党规 3党员之路 4我加入的国家政策
    public void openPartyPolicy(Context context) {
        TioNewsActivity.start(context, 2, "党政党规");
//        getModel().getNewsCurrReq(2).get(new TioCallback<NewsCurrResp>() {
//
//            @Override
//            public void onTioSuccess(NewsCurrResp newsCurrResp) {
//                if (!newsCurrResp.getAllNewsList().isEmpty()) {
//                    TioBrowserActivity.start(context, getHtml(newsCurrResp.getAllNewsList().get(0).html), "党政党规", true);
//                } else {
//                    TioToast.showShort("暂无数据");
//                }
//            }
//
//            @Override
//            public void onTioError(String msg) {
//                TioToast.showShort("暂无数据");
//            }
//        });

    }

    public void openPartyWay(Context context) {
        TioNewsActivity.start(context, 3, "党员之路");
//        getModel().getNewsCurrReq(3).get(new TioCallback<NewsCurrResp>() {
//
//            @Override
//            public void onTioSuccess(NewsCurrResp newsCurrResp) {
//                if (!newsCurrResp.getAllNewsList().isEmpty()) {
//                    TioBrowserActivity.start(context, getHtml(newsCurrResp.getAllNewsList().get(0).html), "党员之路", true);
//                } else {
//                    TioToast.showShort("暂无数据");
//                }
//            }
//
//            @Override
//            public void onTioError(String msg) {
//                TioToast.showShort("暂无数据");
//            }
//        });
    }

    public void openNPIAEI(Context context) {
        TioNewsActivity.start(context, 4, "我加入的国家政策");
//        getModel().getNewsCurrReq(4).get(new TioCallback<NewsCurrResp>() {
//
//            @Override
//            public void onTioSuccess(NewsCurrResp newsCurrResp) {
//                if (!newsCurrResp.getAllNewsList().isEmpty()) {
//                    TioBrowserActivity.start(context, getHtml(newsCurrResp.getAllNewsList().get(0).html), "我加入的国家政策", true);
//                } else {
//                    TioToast.showShort("暂无数据");
//                }
//            }
//
//            @Override
//            public void onTioError(String msg) {
//                TioToast.showShort("暂无数据");
//            }
//        });
    }

    @Override
    public void init() {
        getView().initUI();
        updateUIData();
    }

    @Override
    public void updateUIData() {
        TioHttpClient.post(this, new UpdatSearchFlagReq(true), new TaoCallback<BaseResp<Void>>() {
            @Override
            public void onSuccess(Response<BaseResp<Void>> response) {
            }

            @Override
            public void onError(Response<BaseResp<Void>> response) {
                super.onError(response);
            }

            @Override
            public void onFinish() {
                super.onFinish();
            }
        });
        TioHttpClient.post(this, new UpdateValidReq(false), new TioCallbackImpl<Void>() {
            @Override
            public void onSuccess(Response<BaseResp<Void>> response) {

            }

            @Override
            public void onError(Response<BaseResp<Void>> response) {
                super.onError(response);
            }

            @Override
            public void onFinish() {
                super.onFinish();
            }
        });

        getModel().getUserCurrReq().get(new TioCallback<UserCurrResp>() {
            @Override
            public void onTioSuccess(UserCurrResp userCurrResp) {
                getView().updateUI(userCurrResp);
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });

        getModel().getUserBalanceReq().get(new TioCallback<PayGetWalletInfoResp>() {

            @Override
            public void onTioSuccess(PayGetWalletInfoResp payGetWalletInfoResp) {
                getView().updateBalance(payGetWalletInfoResp);
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });

    }

}
