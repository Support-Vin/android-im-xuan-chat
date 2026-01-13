package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.PayGetWalletInfoResp;
import com.watayouxiang.httpclient.preferences.HttpCache;

import java.lang.reflect.Type;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/17
 *     desc   :
 * </pre>
 */
public class PayGetWalletInfoReq extends BaseReq<PayGetWalletInfoResp> {


    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }


    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap();
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<PayGetWalletInfoResp>>() {
        }.getType();
    }

    @Override
    public String path() {
        //钱接口替换
//        return "/mytio/pay/getWalletInfo.tio_x";
        return "/mytio/ext/api.tio_x?apiPath=/app-api/account/memberAccount/center/balance";
    }
}
