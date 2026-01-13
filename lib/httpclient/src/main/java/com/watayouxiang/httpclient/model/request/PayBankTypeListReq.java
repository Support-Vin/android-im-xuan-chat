package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.PayBankTypeListResp;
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
public class PayBankTypeListReq extends BaseReq<PayBankTypeListResp> {


    private final String bankType;

    public PayBankTypeListReq(String bankType) {
        this.bankType = bankType;
    }

    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap().append("bankType", bankType);
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<PayBankTypeListResp>>() {
        }.getType();
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/app-api/account/memberBankAccount/supportBank";
    }
}
