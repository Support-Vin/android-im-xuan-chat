package com.tiocloud.chat.mvp.launcher;

import com.lzy.okgo.cache.CacheMode;
import com.watayouxiang.androidutils.tools.TioLogger;
import com.watayouxiang.db.dao.CurrUserTableCrud;
import com.watayouxiang.httpclient.callback.TioCallbackImpl;
import com.watayouxiang.httpclient.model.request.ConfigReq;
import com.watayouxiang.httpclient.model.response.ConfigResp;

/**
 * author : TaoWang
 * date : 2020-02-12
 * desc :
 */
public class LauncherModel extends LauncherContract.Model {
    @Override
    public void requestConfig(final DataProxy<Void> proxy) {
        ConfigReq configReq = new ConfigReq();
        configReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        configReq.setCancelTag(this);
        configReq.get(new TioCallbackImpl<ConfigResp>() {
            @Override
            public void onTioSuccess(ConfigResp configResp) {
                TioLogger.d("req config success: " + configResp.toString());
                // 回调
                proxy.onSuccess(null);
            }

            @Override
            public void onTioError(String msg) {
                TioLogger.d("req config error: " + msg);
                if (msg != null) {
                    proxy.onFailure(msg);
                }
            }
        });
    }

    @Override
    public boolean isLogin() {
        return CurrUserTableCrud.curr_isLogin();
    }
}
