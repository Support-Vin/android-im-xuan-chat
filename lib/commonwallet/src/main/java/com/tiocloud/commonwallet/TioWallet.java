package com.tiocloud.commonwallet;

//import com.tiocloud.commonwallet.newpay.NewPayWallet;

import com.tiocloud.commonwallet.payease.PayEaseWallet;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2021/03/03
 *     desc   :
 * </pre>
 */
public class TioWallet {
//    private static final iWallet WALLET = new NewPayWallet();
    private static final iWallet WALLET = new PayEaseWallet();

    public static iWallet getWallet() {
        return WALLET;
    }
}
