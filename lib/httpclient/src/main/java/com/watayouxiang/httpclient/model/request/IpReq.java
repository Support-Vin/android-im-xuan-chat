package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.ImServerResp;
import com.watayouxiang.httpclient.model.response.IpResp;

import java.lang.reflect.Type;


public class IpReq extends BaseReq<IpResp> {
    @Override
    public String path() {
        return "/mytio/domain/list";
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap()
                .append("tio_site_from_android", "1");
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<IpResp>>() {
        }.getType();
    }
}
