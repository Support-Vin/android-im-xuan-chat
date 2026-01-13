package com.watayouxiang.httpclient.model.response;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * author : TaoWang
 * date : 2020-01-07
 * desc :
 */
public class BannerCurrResp implements Serializable {

    /**
     * total : 1
     * current : 1
     * pages : 1
     * size : 10
     * records : [{"jumpType":0,"creator":"admin","showMemberType":1,"showTimeType":1,"updateTime":"1744977888000","remark":"2342","sort":32,"updater":"admin","terminalType":[1,2,3,4],"jumpContent":"/","createTime":"1744952209000","id":4,"endTime":"4070880000000","imagePc":"https://res.gnsiqnwe.net.cn/upload/202504/recruit/cmp/logo/18/8471/1096126/88074179/74541287547/103/045642/1913094314062389248.png","imageH5":"https://res.gnsiqnwe.net.cn/upload/202504/recruit/cmp/logo/18/8471/1096126/88074179/74541287547/103/045642/1913094314062389248.png","imgType":2,"status":true}]
     */

    public int total;
    public int current;
    public int pages;
    public int size;
    public List<RecordsBean> records;

    public List<BannerNews> bannerNewsList;

    public List<BannerNews> getBannerNewsList() {
        bannerNewsList = new ArrayList<>();
        if (records != null) {
            for (RecordsBean bean : records) {
                BannerNews news = new BannerNews();
                news.imageUrl = bean.imagePc;
                bannerNewsList.add(news);
            }
        }
        return bannerNewsList;
    }

    public static class BannerNews implements Serializable {

        public String imageUrl;

        public String imageToUrl;

        @NonNull
        @Override
        public String toString() {
            return "BannerNews{" +
                    "imageUrl='" + imageUrl + '\'' +
                    ", imageToUrl=" + imageToUrl +
                    '}';
        }
    }


    public static class RecordsBean implements Serializable {
        /**
         * jumpType : 0
         * creator : admin
         * showMemberType : 1
         * showTimeType : 1
         * updateTime : 1744977888000
         * remark : 2342
         * sort : 32
         * updater : admin
         * terminalType : [1,2,3,4]
         * jumpContent : /
         * createTime : 1744952209000
         * id : 4
         * endTime : 4070880000000
         * imagePc : https://res.gnsiqnwe.net.cn/upload/202504/recruit/cmp/logo/18/8471/1096126/88074179/74541287547/103/045642/1913094314062389248.png
         * imageH5 : https://res.gnsiqnwe.net.cn/upload/202504/recruit/cmp/logo/18/8471/1096126/88074179/74541287547/103/045642/1913094314062389248.png
         * imgType : 2
         * status : true
         */

        public int jumpType;
        public String creator;
        public int showMemberType;
        public int showTimeType;
        public String updateTime;
        public String remark;
        public int sort;
        public String updater;
        public String jumpContent;
        public String createTime;
        public int id;
        public String endTime;
        public String imagePc;
        public String imageH5;
        public int imgType;
        public boolean status;
        public List<Integer> terminalType;
        
    }
}
