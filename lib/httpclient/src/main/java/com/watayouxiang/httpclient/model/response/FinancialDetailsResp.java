package com.watayouxiang.httpclient.model.response;

import java.io.Serializable;
import java.util.List;

public class FinancialDetailsResp implements Serializable {

    /**
     * "total": 28,
     * "current": 1,
     * "pages": 1,
     * "size": 10,
     */
    public int total;
    public int current;
    public int pages;
    public int size;

    public List<Data> records;

    public boolean isFirstPage() {
        return current == 1;
    }

    public boolean isLastPage() {
        return pages == current;
    }


    public static class Data implements Serializable {


        /**
         * "amount": "500.00",
         * "refTypeName": "签到奖励积分",
         * "refOrderNo": "25051220500772887599",
         * "uid": 100018,
         * "createTime": "1747054500000",
         * "refTypeGroupName": "红利",
         * "refDesc": "签到奖励积分",
         * "beforeBalance": "10.00",
         * "createUser": "100018",
         * "afterBalance": "510.00",
         * "username": "13722334455"
         */

        public String amount;
        public String refTypeName;
        public String refOrderNo;
        public String uid;
        public String createTime;
        public String refTypeGroupName;
        public String refDesc;
        public String beforeBalance;
        public String createUser;
        public String afterBalance;
        public String username;


    }
}
