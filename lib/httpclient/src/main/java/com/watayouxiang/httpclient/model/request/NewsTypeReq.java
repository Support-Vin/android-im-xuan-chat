package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.response.NewsTypeResp;
import com.watayouxiang.httpclient.model.response.UserCurrResp;
import com.watayouxiang.httpclient.preferences.HttpCache;

import java.lang.reflect.Type;
import java.util.List;

/**
 * author : TaoWang
 * date : 2020-01-07
 * desc : 获取当前用户信息
 *
 * @see UserCurrResp
 */
public class NewsTypeReq extends BaseReq<List<NewsTypeResp>> {


    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/app-api/member/article/types";
    }


    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<List<NewsTypeResp>>>() {
        }.getType();
    }
}
