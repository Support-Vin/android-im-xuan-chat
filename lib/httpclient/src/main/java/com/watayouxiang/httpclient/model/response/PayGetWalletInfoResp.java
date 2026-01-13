package com.watayouxiang.httpclient.model.response;

import java.io.Serializable;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/17
 *     desc   :
 * </pre>
 */
public class PayGetWalletInfoResp implements Serializable {

    public double freeze;
    public double balance;
    public double score;
    public double allAmount;
    public double bonus;

}
