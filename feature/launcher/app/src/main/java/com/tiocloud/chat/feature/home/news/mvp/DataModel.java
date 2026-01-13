package com.tiocloud.chat.feature.home.news.mvp;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.watayouxiang.httpclient.model.response.NewsTypeDataResp;

public class DataModel implements MultiItemEntity {
    public NewsTypeDataResp.NewsData data;

    public DataModel(NewsTypeDataResp.NewsData data) {
        this.data = data;
    }

    @Override
    public int getItemType() {
        return 0;
    }
}
