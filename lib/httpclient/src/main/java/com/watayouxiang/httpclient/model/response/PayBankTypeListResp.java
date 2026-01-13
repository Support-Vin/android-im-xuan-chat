package com.watayouxiang.httpclient.model.response;

import java.util.ArrayList;

public class PayBankTypeListResp extends ArrayList<PayBankTypeListResp.Data> {

    /**
     * id		integer(int64)
     * bankName	银行名称	string
     * bankCode	银行编码	string
     * bankType	银行类型 1-常规银行，2-数位银行	integer(int32)
     * digitalColumns	数位银行栏位json(eg:username,swift_code,iban...)	string
     * state	状态 0-禁用，1-启用	boolean
     * remark	备注	string
     * logo	银行logo地址
     */

    public static class Data {
        public int id;
        public String bankName;
        public String bankCode;
        public int bankType;
        public String digitalColumns;
        public boolean state;
        public String remark;
        public String logo;
    }

}
