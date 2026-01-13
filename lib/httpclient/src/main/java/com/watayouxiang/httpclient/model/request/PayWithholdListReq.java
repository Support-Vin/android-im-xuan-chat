package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.PayWithholdListResp;
import com.watayouxiang.httpclient.preferences.HttpCache;

import java.lang.reflect.Type;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/27
 *     desc   :
 * </pre>
 */
public class PayWithholdListReq extends BaseReq<PayWithholdListResp> {

    private final String pageNumber;

    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    public PayWithholdListReq(String pageNumber) {
        this.pageNumber = pageNumber;
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap().append("model", "{\"model\": {},\"size\": 20,\"current\": " + pageNumber + "}");
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<PayWithholdListResp>>() {
        }.getType();
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/admin-api/account/memberWithdraw/query";
    }
}
