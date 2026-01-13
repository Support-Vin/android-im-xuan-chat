package com.tiocloud.chat.feature.team.mvp;

import android.content.Context;
import android.content.pm.PackageManager;

import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.model.Response;
import com.tiocloud.chat.feature.settings.mvp.SettingsContract;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TaoCallback;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.callback.TioCallbackImpl;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.request.MyTeamListReq;
import com.watayouxiang.httpclient.model.request.UpdatSearchFlagReq;
import com.watayouxiang.httpclient.model.request.UpdateValidReq;
import com.watayouxiang.httpclient.model.request.UserCurrReq;
import com.watayouxiang.httpclient.model.response.UserCurrResp;

/**
 * author : TaoWang
 * date : 2020-02-19
 * desc :
 */
public class TeamModel extends TeamContract.Model {

    @Override
    public UserCurrReq getUserCurrReq() {
        UserCurrReq userCurrReq = new UserCurrReq();
        userCurrReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        userCurrReq.setCancelTag(this);
        return userCurrReq;
    }

    @Override
    public MyTeamListReq getMyTeamListReq(int grade) {
        MyTeamListReq myTeamListReq = new MyTeamListReq(grade);
        myTeamListReq.setCacheMode(CacheMode.REQUEST_FAILED_READ_CACHE);
        myTeamListReq.setCancelTag(this);
        return myTeamListReq;
    }
}
