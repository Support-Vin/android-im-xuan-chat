package com.tiocloud.chat.feature.team.mvp;


import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.mvp.BasePresenter;
import com.watayouxiang.androidutils.mvp.BaseView;
import com.watayouxiang.httpclient.model.request.MyTeamListReq;
import com.watayouxiang.httpclient.model.request.UserCurrReq;
import com.watayouxiang.httpclient.model.response.MyTeamListResp;
import com.watayouxiang.httpclient.model.response.MyTeamResp;
import com.watayouxiang.httpclient.model.response.UserCurrResp;

import java.util.List;

public interface TeamContract {

    interface View extends BaseView {

        void upgradeIncome(double myTeamResp);
        void upgradeUserInfo(UserCurrResp userCurrResp);
        void upgradeTeamUsers(List<MyTeamListResp.MyTeamUser> list);

        void selectLevelViewChange(int level);

        void initUI();
    }

    abstract class ViewHolder {
        public ViewHolder(View root) {
            initHolder(root);
        }



        abstract void initHolder(View root);
    }

    abstract class Model extends BaseModel {

        public abstract UserCurrReq getUserCurrReq();

        public abstract MyTeamListReq getMyTeamListReq(int grade);

    }


    abstract class Presenter extends BasePresenter<Model, View> {
        public Presenter(Model model, View view) {
            super(model, view);
        }

        public abstract void init();

        public abstract void selectLevelViewChange(int i);
    }
}
