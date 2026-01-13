package com.tiocloud.chat.feature.main.mvp;

import com.lzy.okgo.cache.CacheMode;
import com.watayouxiang.httpclient.model.request.ApplyDataReq;

/**
 * author : TaoWang
 * date : 2020-02-12
 * desc :
 */
public class MainModel extends MainContract.Model {
    @Override
    public ApplyDataReq getApplyDataReq() {
        ApplyDataReq applyDataReq = new ApplyDataReq();
        applyDataReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        applyDataReq.setCancelTag(this);
        return applyDataReq;
    }

}
