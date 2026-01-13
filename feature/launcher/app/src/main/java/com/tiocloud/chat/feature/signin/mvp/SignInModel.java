package com.tiocloud.chat.feature.signin.mvp;

import com.lzy.okgo.cache.CacheMode;
import com.watayouxiang.httpclient.model.request.BannerCurrReq;
import com.watayouxiang.httpclient.model.request.SigInDateListReq;
import com.watayouxiang.httpclient.model.request.SigInReq;

public class SignInModel extends SignInContract.Model {

    @Override
    public SigInDateListReq getSiginDateListReq() {
        SigInDateListReq req = new SigInDateListReq();
        req.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        req.setCancelTag(this);
        return req;
    }

    @Override
    public BannerCurrReq getBannerCurrReq() {
        BannerCurrReq bannerCurrReq = new BannerCurrReq(2, "{\"model\": {\"imgType\": 1},\"size\": 10,\"current\": 1}");
        bannerCurrReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        bannerCurrReq.setCancelTag(this);
        return bannerCurrReq;
    }

    @Override
    public SigInReq getSiginReq() {
        SigInReq req = new SigInReq();
        req.setCancelTag(this);
        return req;
    }

}
