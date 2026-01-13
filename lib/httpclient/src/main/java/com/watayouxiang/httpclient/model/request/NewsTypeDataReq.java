package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.NewsTypeDataResp;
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
public class NewsTypeDataReq extends BaseReq<NewsTypeDataResp> {

    private final int type;
    private final int size;
    private final int current;

    public NewsTypeDataReq(int type, int size, int current) {
        this.type = type;
        this.size = size;
        this.current = current;
    }

    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    @Override
    public String path() {
//        return "/mytio/ext/api.tio_x?apiPath=/app-api/member/article/page";
        return "/mytio/ext/api.tio_x?apiPath=/app-api/member/notice/page";
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap()
                .append("model", "{\"model\": {\"messageType\": " + type + "},\"size\": " + size + ",\"current\": " + current + "}");
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<NewsTypeDataResp>>() {
        }.getType();
    }
}
