package com.watayouxiang.httpclient.model.response;

import java.io.Serializable;

public class AddBankResp implements Serializable {
    /**
     * bankAccount : 1111111111
     * bankBranch : 123123
     * bankType : 1
     * bankName : 中国建设银行
     * id : 10
     */

    public String bankAccount;
    public String bankBranch;
    public int bankType;
    public String bankName;
    public int id;

   
    /**
     * id	记录ID	integer(int64)
     * bankType	银行类型 1:普通银行 2:数位银行	integer(int32)
     * bankName	银行名称	string
     * bankBranch	支行名称	string
     * bankAccount	银行账号	string
     * realName	真实姓名	string
     * bankField	栏位	string
     * remark	备注	string
     * logo
     */



}
