package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.AddBankResp;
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
public class AddBankReq extends BaseReq<AddBankResp> {


    private final String bankType;
    private final String bankId;
    private final String bankBranch;
    private final String bankAccount;
    private final String bankField;
    private final String remark;

    public AddBankReq(String bankType,
                      String bankId,
                      String bankBranch,
                      String bankAccount,
                      String bankField,
                      String remark) {
        this.bankType = bankType;
        this.bankId = bankId;
        this.bankBranch = bankBranch;
        this.bankAccount = bankAccount;
        this.bankField = bankField;
        this.remark = remark;
    }

    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap()
                .append("bankType", bankType)
                .append("bankId", bankId)
                .append("bankBranch", bankBranch)
                .append("bankAccount", bankAccount)
                .append("bankField", bankField)
                .append("remark", remark)
                ;
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<AddBankResp>>() {
        }.getType();
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/app-api/account/memberBankAccount/addMemberBank";
    }
}
