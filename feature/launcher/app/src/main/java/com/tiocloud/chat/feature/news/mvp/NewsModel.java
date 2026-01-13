package com.tiocloud.chat.feature.news.mvp;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.watayouxiang.httpclient.model.response.NewsCurrResp;

public class NewsModel implements MultiItemEntity {

    public NewsCurrResp.News data;

    public NewsModel(NewsCurrResp.News data) {
        this.data = data;
    }

    @Override
    public int getItemType() {
        return 0;
    }
}
