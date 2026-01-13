package com.tiocloud.chat.feature.team.mvp;

import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.request.MyIncomeReq;
import com.watayouxiang.httpclient.model.response.MyIncomeResp;
import com.watayouxiang.httpclient.model.response.MyTeamListResp;
import com.watayouxiang.httpclient.model.response.UserCurrResp;

/**
 * author : TaoWang
 * date : 2020-02-19
 * desc :
 */
public class TeamPresenter extends TeamContract.Presenter {

    private static int index = 0;

    public TeamPresenter(TeamContract.View view) {
        super(new TeamModel(), view);
    }

    private void listRefresh() {
        getModel().getMyTeamListReq(index + 1).get(new TioCallback<MyTeamListResp>() {
            @Override
            public void onTioSuccess(MyTeamListResp myTeamListResp) {
                if (myTeamListResp != null) {
                    getView().upgradeTeamUsers(myTeamListResp.getAllUser());
                }
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
    }

    @Override
    public void init() {
        getView().initUI();
        getModel().getUserCurrReq().get(new TioCallback<UserCurrResp>() {
            @Override
            public void onTioSuccess(UserCurrResp userCurrResp) {
                getView().upgradeUserInfo(userCurrResp);
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
        listRefresh();
        new MyIncomeReq().get(new TioCallback<MyIncomeResp>() {
            @Override
            public void onTioSuccess(MyIncomeResp resp) {
                getView().upgradeIncome(resp.rewardAmount);
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
    }


    @Override
    public void selectLevelViewChange(int i) {
        index = i;
        getView().selectLevelViewChange(i);
        listRefresh();
    }
}
