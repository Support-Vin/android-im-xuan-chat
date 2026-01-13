package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.MyTeamListResp;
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
public class MyTeamListReq extends BaseReq<MyTeamListResp> {

    private final int grade;

    public MyTeamListReq(int grade) {
        this.grade = grade;
    }

    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap()
                .append("model", "{\"model\": {\"grade\": " + grade + "},\"size\": 1000,\"current\": 1}");
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/app-api/agent/team/page";
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<MyTeamListResp>>() {
        }.getType();
    }
}
