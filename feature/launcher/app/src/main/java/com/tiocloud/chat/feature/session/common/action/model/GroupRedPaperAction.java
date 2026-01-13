package com.tiocloud.chat.feature.session.common.action.model;

import com.tiocloud.chat.R;
import com.tiocloud.chat.feature.session.common.action.model.base.BaseRedPaperAction;
import com.tiocloud.commonwallet.TioWallet;
import com.tiocloud.newpay.feature.redpaper.RedPaperActivity;

/**
 * author : TaoWang
 * date : 2020/3/5
 * desc :
 */
public class GroupRedPaperAction extends BaseRedPaperAction {
    public GroupRedPaperAction() {
        super(R.drawable.ic_red_paper_session_enable, R.string.red_paper);
    }

    @Override
    public void onClick() {
        //TioWallet.getWallet().RedPaperActivity_startGroup(activity, chatLinkId);
        RedPaperActivity.startGroup(activity, chatLinkId);
    }
}
