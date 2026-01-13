package com.tiocloud.chat.feature.home.news.mvp;

import com.lzy.okgo.cache.CacheMode;
import com.watayouxiang.httpclient.model.request.BannerCurrReq;
import com.watayouxiang.httpclient.model.request.NewsTypeDataReq;
import com.watayouxiang.httpclient.model.request.NewsTypeReq;

public class NewsModel extends NewsContract.Model {

    @Override
    public NewsTypeReq getNewsTypeReq() {
        NewsTypeReq newsTypeReq = new NewsTypeReq();
        newsTypeReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        newsTypeReq.setCancelTag(this);
        return newsTypeReq;
    }

    @Override
    public BannerCurrReq getBannerNewsList() {
        BannerCurrReq bannerCurrReq = new BannerCurrReq(2, "{\"model\": {\"imgType\": 2},\"size\": 10,\"current\": 1}");
        bannerCurrReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        bannerCurrReq.setCancelTag(this);
        return bannerCurrReq;
    }

    @Override
    public NewsTypeDataReq getNewsTypeDataReq(int type, int size, int current) {
        NewsTypeDataReq newsTypeDataReq = new NewsTypeDataReq(type, size, current);
        newsTypeDataReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        newsTypeDataReq.setCancelTag(this);
        return newsTypeDataReq;
    }


}
