package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.BannerCurrResp;
import com.watayouxiang.httpclient.model.response.UserCurrResp;
import com.watayouxiang.httpclient.preferences.HttpCache;

import java.lang.reflect.Type;

/**
 * author : TaoWang
 * date : 2020-01-07
 * desc : 获取当前用户信息
 *
 * @see UserCurrResp
 */
public class BannerCurrReq extends BaseReq<BannerCurrResp> {


    private final int description;
    private final String model;

    public BannerCurrReq(int description, String model) {
        this.description = description;
        this.model = model;
    }

    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/app-api/member/banner/list";
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap()
                .append("description", String.valueOf(description))
                .append("model", model);
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<BannerCurrResp>>() {
        }.getType();
    }
}
