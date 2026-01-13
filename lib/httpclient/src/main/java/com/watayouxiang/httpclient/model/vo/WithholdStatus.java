package com.watayouxiang.httpclient.model.vo;

import androidx.annotation.Nullable;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/30
 *     desc   : 提现状态（易支付）
 * </pre>
 */
public class WithholdStatus {
    /**
     * 正常
     */
    public static final String SUCCESS = "SUCCESS";
    /**
     * 失败
     */
    public static final String FAIL = "FAIL";
    /**
     * 处理中
     */
    public static final String PROCESS = "PROCESS";
    /**
     * 初始化
     */
    public static final String INIT = "INIT";
    /**
     * 取消
     */
    public static final String CANCEL = "CANCEL";

    public static boolean isSuccess(String status) {
        return SUCCESS.equals(newPay2payEase(status));
    }

    @Nullable
    public static String getDesc(String status) {
        String desc = null;
        //状态 1.待审核 2.待出款 3.提现成功 4.出款请求超时 5.已拒绝 6.付款中 7.已支付 8.付款失败 9.待审核(锁定中) 10.待出款(锁定中)
        switch (status) {
            case "1":
                desc = "待审核";
                break;
            case "2":
                desc = "待出款";
                break;
            case "3":
                desc = "提现成功";
                break;
            case "4":
                desc = "出款请求超时";
                break;
            case "5":
                desc = "已拒绝";
                break;
            case "6":
                desc = "付款中";
                break;
            case "7":
                desc = "已支付";
                break;
            case "8":
                desc = "付款失败";
                break;
            case "9":
                desc = "待审核(锁定中)";
                break;
            case "10":
                desc = "待出款(锁定中)";
                break;
        }
        return desc;
    }

    @Nullable
    public static String newPay2payEase(String status) {
        //状态 1.待审核 2.待出款 3.提现成功 4.出款请求超时 5.已拒绝 6.付款中 7.已支付 8.付款失败 9.待审核(锁定中) 10.待出款(锁定中)
        // 1成功，2处理中，3失败
        if ("3".equals(status) || "7".equals(status)) {
            return SUCCESS;
        } else if ("1".equals(status) || "2".equals(status) || "6".equals(status) || "9".equals(status) || "10".equals(status)) {
            return PROCESS;
        } else if ("4".equals(status) || "5".equals(status) || "8".equals(status)) {
            return FAIL;
        }
        return null;
    }
}
