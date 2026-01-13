package com.watayouxiang.httpclient.model.response;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class NewsTypeDataResp implements Serializable {

    public int total;
    public int current;
    public int pages;
    public int size;

    public boolean isFirstPage() {
        if (current != 0) {
            return current == 1;
        } else {
            return true;
        }
    }

    public boolean isLastPage() {
        if (pages > 0) {
            return pages == current;
        } else {
            return true;
        }
    }

    public List<NewsData> records;


    public static class NewsData implements Serializable {

        private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss", Locale.getDefault());


        public String title;

        public String image;

        public String content;

        public String link;
        public String updateTime;

        //将时间转换成字符串2026年10月8日 15:23:34
        public String getFormattedUpdateTime() {
            if (updateTime != null && !updateTime.isEmpty()) {
                try {
                    long timeMillis = Long.parseLong(updateTime);
                    return sdf.format(new Date(timeMillis));
                } catch (NumberFormatException e) {
                    // 如果转换失败，返回原始值或空字符串
                    return updateTime;
                }
            }
            return "";
        }

    }

}
