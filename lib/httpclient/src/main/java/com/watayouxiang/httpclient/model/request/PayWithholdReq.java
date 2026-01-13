package com.watayouxiang.httpclient.model.request;

import com.google.gson.reflect.TypeToken;
import com.watayouxiang.httpclient.model.BaseReq;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.TioMap;
import com.watayouxiang.httpclient.model.response.PayWithholdResp;
import com.watayouxiang.httpclient.preferences.HttpCache;
import com.watayouxiang.httpclient.utils.MD5Utils;

import java.lang.reflect.Type;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/18
 *     desc   :
 * </pre>
 */
public class PayWithholdReq extends BaseReq<PayWithholdResp> {
    /**
     * 充值金额，字符串，分
     */
    private final String amount;
    /**
     * 类型，1_银行卡转账 2_虚拟币转账 3_位银行转账
     */
    private int withdrawType;
    /**
     * 提现的银行卡签约号
     */
    private String bindAccountId;
    /**
     * 支付密码加密同登录
     */
    private String withdrawPassword;

    @Override
    public String baseUrl() {
//        return "https://apics.lsoeoqnwis.net.cn";
        return HttpCache.getBaseUrl();
    }

    // 易支付
    public PayWithholdReq(String amount) {
        this.amount = amount;
    }

    // 新生支付
    public PayWithholdReq(String amount, String bindAccountId, String paypwd, String phone, int withdrawType) {
        this.amount = amount;
        this.bindAccountId = bindAccountId;
        this.withdrawType = withdrawType;
        this.withdrawPassword = MD5Utils.getMd5("${" + phone + "}" + paypwd);
    }

    @Override
    public TioMap<String, String> params() {
        return TioMap.getParamMap()
                .append("amount", amount)
                .append("withdrawType", String.valueOf(withdrawType))
                .append("bindAccountId", bindAccountId)
                .append("withdrawPassword", withdrawPassword)
                ;
    }

    @Override
    public Type bodyType() {
        return new TypeToken<BaseResp<PayWithholdResp>>() {
        }.getType();
    }

    @Override
    public String path() {
        return "/mytio/ext/api.tio_x?apiPath=/app-api/account/memberWithdraw/submit";
    }
}
