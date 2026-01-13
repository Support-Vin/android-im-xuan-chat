package com.watayouxiang.httpclient.model.response;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/18
 *     desc   :
 * </pre>
 */
public class PayWithholdResp {

    /**
     * "bankAccount": "123123123123",
     * "amount": "2100.00",
     * "orderNo": "25051222400600640246",
     * "bankBranch": "qweqwe",
     * "fee": "0.00",
     * "bankName": "中国农业银行",
     * "adminFee": "0.00",
     * "type": 1,
     * "payAmount": "2100000.00",
     * "exchangeRate": "0.00",
     * "createTime": "1747060806621",
     * "adminFeeRate": "0.00",
     * "currency": "CNY",
     * "status": 1
     */

    public String orderNo;
    public String walletId;
    public String amount;
    public String serialnumber;
    public String arrivalAmount;
    public String merchantId;
    public String orderStatus;
    public String token;
    public String createDateTime;

    public String id;
    public String reqid;

    public String getWalletId() {
        return walletId;
    }

    public void setWalletId(String walletId) {
        this.walletId = walletId;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getSerialnumber() {
        return serialnumber;
    }

    public void setSerialnumber(String serialnumber) {
        this.serialnumber = serialnumber;
    }

    public String getArrivalAmount() {
        return arrivalAmount;
    }

    public void setArrivalAmount(String arrivalAmount) {
        this.arrivalAmount = arrivalAmount;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getCreateDateTime() {
        return createDateTime;
    }

    public void setCreateDateTime(String createDateTime) {
        this.createDateTime = createDateTime;
    }
}
