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
public class NewsCurrResp implements Serializable {


    /**
     * code : 200
     * data : {"total":1,"current":1,"pages":1,"size":100,"records":[{"note":"123234325325","image":"https://res.gnsiqnwe.net.cn/upload/202504/recruit/cmp/logo/18/8471/1096126/88074179/74541287547/118/131922/1913220815512543232.jpg","toTag":[],"unreadCount":31,"updateTime":"1745565018000","showStatus":false,"isIndex":0,"title":"2323","readCount":0,"content":"<!DOCTYPE html>\n<html>\n\n<head>\n  <meta charset=\"UTF-8\" />\n  <meta name=\"description\" content=\"喧语APP 技术支持\">\n  <meta name=\"format-detection\" content=\"telephone=no\">\n  <meta http-equiv=\"x-dns-prefetch-control\" content=\"on\">\n  <meta name=\"viewport\" content=\"width=device-width,minimum-scale=1.0,maximum-scale=1.0,user-scalable=no\">\n  <title>喧语APP 技术支持<\/title>\n  <style>\n    * {\n      margin: 0;\n      padding: 0;\n    }\n\n    body {\n      font-family: sans-serif;\n      line-height: 1.6;\n      padding: 10px;\n      color: #333;\n    }\n\n    h1,\n    h2,\n    h3 {\n      margin-top: 20px;\n      margin-bottom: 10px;\n      font-weight: normal;\n    }\n\n    p {\n      margin-bottom: 10px;\n    }\n\n    ol,\n    ul {\n      margin-bottom: 10px;\n    }\n\n    li {\n      list-style: disc;\n      margin-left: 10px;\n    }\n\n    p,\n    li {\n      color: #333;\n    }\n\n    .strong {\n      font-weight: bold;\n    }\n\n    strong {\n      font-weight: bold;\n    }\n    .un-style, .un-style li {\n      list-style: none;\n    }\n  <\/style>\n<\/head>\n\n<body>\n\n  <h1>技术支持<\/h1>\n\n  <p>这里是关于 喧语应用的技术支持页面。<\/p>\n  <p>如果您有任何问题，请留言联系。<\/p>\n  <p>电子邮件地址：[gg2eiok0o@weingpo.com]<\/p>\n\n<\/body>\n\n<\/html>","sendTime":"1743931650000","updater":"admin01","deleteCount":0,"toLevel":[],"messageType":2,"targetNum":31,"sendType":1,"id":2,"receiveType":0,"status":0}]}
     * msg : ok
     * ok : true
     * traceId : f4c9dd49fc9f3200
     */

    public static class News implements Serializable {
        public String title;
        public String image;
        public String html;
        public String note;

        //toString
        @NonNull
        @Override
        public String toString() {
            return "News{" +
                    "title='" + title + '\'' +
                    ", image='" + image + '\'' +
                    ", html='" + html + '\'' +
                    ", note='" + note + '\'' +
                    '}';
        }
    }

    public List<News> getAllNewsList() {
        ArrayList<News> allNewsList = new ArrayList<>();
        if (records != null && !records.isEmpty()) {
            for (RecordsBean bean : records) {
                News news = new News();
                news.title = bean.title;
                news.note = bean.note;
                news.html = bean.content;
                news.image = bean.image;
                allNewsList.add(news);
            }
        }
        return allNewsList;
    }


    /**
     * total : 1
     * current : 1
     * pages : 1
     * size : 100
     * records : [{"note":"123234325325","image":"https://res.gnsiqnwe.net.cn/upload/202504/recruit/cmp/logo/18/8471/1096126/88074179/74541287547/118/131922/1913220815512543232.jpg","toTag":[],"unreadCount":31,"updateTime":"1745565018000","showStatus":false,"isIndex":0,"title":"2323","readCount":0,"content":"<!DOCTYPE html>\n<html>\n\n<head>\n  <meta charset=\"UTF-8\" />\n  <meta name=\"description\" content=\"喧语APP 技术支持\">\n  <meta name=\"format-detection\" content=\"telephone=no\">\n  <meta http-equiv=\"x-dns-prefetch-control\" content=\"on\">\n  <meta name=\"viewport\" content=\"width=device-width,minimum-scale=1.0,maximum-scale=1.0,user-scalable=no\">\n  <title>喧语APP 技术支持<\/title>\n  <style>\n    * {\n      margin: 0;\n      padding: 0;\n    }\n\n    body {\n      font-family: sans-serif;\n      line-height: 1.6;\n      padding: 10px;\n      color: #333;\n    }\n\n    h1,\n    h2,\n    h3 {\n      margin-top: 20px;\n      margin-bottom: 10px;\n      font-weight: normal;\n    }\n\n    p {\n      margin-bottom: 10px;\n    }\n\n    ol,\n    ul {\n      margin-bottom: 10px;\n    }\n\n    li {\n      list-style: disc;\n      margin-left: 10px;\n    }\n\n    p,\n    li {\n      color: #333;\n    }\n\n    .strong {\n      font-weight: bold;\n    }\n\n    strong {\n      font-weight: bold;\n    }\n    .un-style, .un-style li {\n      list-style: none;\n    }\n  <\/style>\n<\/head>\n\n<body>\n\n  <h1>技术支持<\/h1>\n\n  <p>这里是关于 喧语应用的技术支持页面。<\/p>\n  <p>如果您有任何问题，请留言联系。<\/p>\n  <p>电子邮件地址：[gg2eiok0o@weingpo.com]<\/p>\n\n<\/body>\n\n<\/html>","sendTime":"1743931650000","updater":"admin01","deleteCount":0,"toLevel":[],"messageType":2,"targetNum":31,"sendType":1,"id":2,"receiveType":0,"status":0}]
     */

    public int total;
    public int current;
    public int pages;
    public int size;
    public List<RecordsBean> records;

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

    public static class RecordsBean implements Serializable {
        /**
         * note : 123234325325
         * image : https://res.gnsiqnwe.net.cn/upload/202504/recruit/cmp/logo/18/8471/1096126/88074179/74541287547/118/131922/1913220815512543232.jpg
         * toTag : []
         * unreadCount : 31
         * updateTime : 1745565018000
         * showStatus : false
         * isIndex : 0
         * title : 2323
         * readCount : 0
         * content : <!DOCTYPE html>
         * <html>
         *
         * <head>
         * <meta charset="UTF-8" />
         * <meta name="description" content="喧语APP 技术支持">
         * <meta name="format-detection" content="telephone=no">
         * <meta http-equiv="x-dns-prefetch-control" content="on">
         * <meta name="viewport" content="width=device-width,minimum-scale=1.0,maximum-scale=1.0,user-scalable=no">
         * <title>喧语APP 技术支持</title>
         * <style>
         * {
         * margin: 0;
         * padding: 0;
         * }
         * <p>
         * body {
         * font-family: sans-serif;
         * line-height: 1.6;
         * padding: 10px;
         * color: #333;
         * }
         * <p>
         * h1,
         * h2,
         * h3 {
         * margin-top: 20px;
         * margin-bottom: 10px;
         * font-weight: normal;
         * }
         * <p>
         * p {
         * margin-bottom: 10px;
         * }
         * <p>
         * ol,
         * ul {
         * margin-bottom: 10px;
         * }
         * <p>
         * li {
         * list-style: disc;
         * margin-left: 10px;
         * }
         * <p>
         * p,
         * li {
         * color: #333;
         * }
         * <p>
         * .strong {
         * font-weight: bold;
         * }
         * <p>
         * strong {
         * font-weight: bold;
         * }
         * .un-style, .un-style li {
         * list-style: none;
         * }
         * </style>
         * </head>
         *
         * <body>
         *
         * <h1>技术支持</h1>
         *
         * <p>这里是关于 喧语应用的技术支持页面。</p>
         * <p>如果您有任何问题，请留言联系。</p>
         * <p>电子邮件地址：[gg2eiok0o@weingpo.com]</p>
         *
         * </body>
         *
         * </html>
         * sendTime : 1743931650000
         * updater : admin01
         * deleteCount : 0
         * toLevel : []
         * messageType : 2
         * targetNum : 31
         * sendType : 1
         * id : 2
         * receiveType : 0
         * status : 0
         */

        public String note;
        public String image;
        public int unreadCount;
        public String updateTime;
        public boolean showStatus;
        public int isIndex;
        public String title;
        public int readCount;
        public String content;
        public String sendTime;
        public String updater;
        public int deleteCount;
        public int messageType;
        public int targetNum;
        public int sendType;
        public int id;
        public int receiveType;
        public int status;
        public List<Integer> toTag;
        public List<Integer> toLevel;
    }
}
