package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.PayBankCardListResp;
import com.watayouxiang.httpclient.preferences.HttpCache;

import java.lang.reflect.Type;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2021/03/15
 *     desc   : 银行卡列表
 * </pre>
 */
public class PayBankCardListReq extends BaseReq<PayBankCardListResp> {


    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap().append("bankType", "3");
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<PayBankCardListResp>>() {
        }.getType();
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/app-api/account/memberBankAccount/memberBankList";
    }
}
