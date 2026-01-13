package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.AddBankResp;
import com.watayouxiang.httpclient.model.response.FinancialDetailsResp;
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
public class FinancialDetailsReq extends BaseReq<FinancialDetailsResp> {

    private final String pageNumber;
    private final String size;
    private final String type;

    public FinancialDetailsReq(String pageNumber, String size,String type) {
        super();
        this.pageNumber = pageNumber;
        this.size = size;
        this.type = type;
    }

    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    @Override
    public TioMap<String, String> params() {
        if(type != null){
            return TioMap.getParamMap()
                    .append("model", "{\"model\": {\"refTypeKey\":\"WITHDRAW_APPLY\"},\"size\": " + size + ",\"current\": " + pageNumber + "}");
        }
        return TioMap.getParamMap()
                .append("model", "{\"model\": {},\"size\": " + size + ",\"current\": " + pageNumber + "}")
                ;
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<FinancialDetailsResp>>() {
        }.getType();
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/app-api/account/memberTransaction/query";
    }
}
