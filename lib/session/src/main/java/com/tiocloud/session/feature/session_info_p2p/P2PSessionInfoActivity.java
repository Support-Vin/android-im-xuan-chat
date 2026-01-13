package com.tiocloud.session.feature.session_info_p2p;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;

import androidx.annotation.Nullable;

import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.lzy.okgo.model.Response;
import com.tiocloud.session.R;
import com.tiocloud.session.TioSession;
import com.tiocloud.session.databinding.SessionSessionInfoP2pActivityBinding;
import com.tiocloud.session.feature.session_info_p2p.mvp.Contract;
import com.tiocloud.session.feature.session_info_p2p.mvp.Presenter;
import com.watayouxiang.androidutils.constant.Extra;
import com.watayouxiang.androidutils.listener.OnSimpleCheckedChangeListener;
import com.watayouxiang.androidutils.page.MvpLightActivity;
import com.watayouxiang.db.dao.CurrUserTableCrud;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TaoCallback;
import com.watayouxiang.httpclient.model.BaseResp;
import com.watayouxiang.httpclient.model.request.DelFriendReq;
import com.watayouxiang.imclient.model.body.wx.WxChatItemInfoResp;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2021/02/03
 *     desc   :
 * </pre>
 */
public class P2PSessionInfoActivity extends MvpLightActivity<Presenter, SessionSessionInfoP2pActivityBinding> implements Contract.View {

    public static void start(Activity context, String chatLinkId, String uid) {
        Intent starter = new Intent(context, P2PSessionInfoActivity.class);
        starter.putExtra(Extra.CHAT_LINK_ID, chatLinkId);
        starter.putExtra(Extra.USER_ID, uid);
        context.startActivityForResult(starter,10001);
    }

    @Override
    protected View statusBar_holder() {
        return binding.statusBar;
    }

    @Override
    protected int getContentViewId() {
        return R.layout.session_session_info_p2p_activity;
    }

    @Override
    public Presenter newPresenter() {
        return new Presenter(this);
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        presenter.init();
    }

    @Override
    public String getUid() {
        return getIntent().getStringExtra(Extra.USER_ID);
    }

    @Override
    public String getChatLinkId() {
        return getIntent().getStringExtra(Extra.CHAT_LINK_ID);
    }

    @Override
    public void onChatInfoResp(WxChatItemInfoResp.DataBean resp) {
        // 头像
        binding.avatarTvName.setText(StringUtils.null2Length0(resp.name));
        binding.avatarTivAvatar.load_tioAvatar(resp.avatar);
        binding.avatarRlContainer.setOnClickListener(view -> TioSession.getBridge().startUserDetailActivity(getActivity(), resp.bizid));
        // 消息免打扰
        binding.dndSwitch.setChecked(resp.isOpenDND());
        binding.dndSwitch.setOnCheckedChangeListener(new OnSimpleCheckedChangeListener() {
            @Override
            public void onUserCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                super.onUserCheckedChanged(compoundButton, isChecked);
                presenter.toggleDNDSwitch(resp.bizid, isChecked, compoundButton);
            }
        });
        // 聊天置顶
        binding.topChatSwitch.setChecked(resp.isTopChat());
        binding.topChatSwitch.setOnCheckedChangeListener(new OnSimpleCheckedChangeListener() {
            @Override
            public void onUserCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                super.onUserCheckedChanged(compoundButton, isChecked);
                presenter.toggleTopChatSwitch(isChecked, compoundButton);
            }
        });
        // 清空聊天记录
        binding.clearRlContainer.setOnClickListener(view -> presenter.showClearChatRecordDialog());
        // 举报用户
        binding.reportRlContainer.setOnClickListener(view -> presenter.showReportDialog());

        if (CurrUserTableCrud.curr_isAdmin()) {
            binding.tvDeleteUser.setVisibility(View.VISIBLE);
            binding.tvDeleteUser.setOnClickListener(view -> {
                binding.tvDeleteUser.setEnabled(false);
                new DeleteFriendDialog(new DeleteFriendDialog.OnBtnListener() {
                    @Override
                    public void onClickPositive(View view, DeleteFriendDialog dialog) {
                        DelFriendReq req = new DelFriendReq(getUid());
                        TioHttpClient.post(this, req, new TaoCallback<BaseResp<String>>() {
                            @Override
                            public void onSuccess(Response<BaseResp<String>> response) {
                                String data = response.body().getData();
                                if (response.body().isOk()) {
                                    Intent resultIntent = new Intent();
                                    resultIntent.putExtra("deleted_uid", getUid());
                                    setResult(RESULT_OK, resultIntent);
                                    finish();
                                    ToastUtils.showShort("删除成功");
                                } else {
                                    ToastUtils.showShort(data);
                                }
                                dialog.dismiss();
                                binding.tvDeleteUser.setEnabled(true);
                            }

                            @Override
                            public void onError(Response<BaseResp<String>> response) {
                                dialog.dismiss();
                                ToastUtils.showShort(response.getException().getMessage());
                                binding.tvDeleteUser.setEnabled(true);
                            }
                        });
                    }

                    @Override
                    public void onClickNegative(View view, DeleteFriendDialog dialog) {
                        dialog.dismiss();
                    }
                }).show_unCancel(this);
            });
        } else {
            binding.tvDeleteUser.setVisibility(View.GONE);
        }
    }

    @Override
    public void resetUI() {
        // 头像
        binding.avatarTvName.setText(StringUtils.null2Length0(null));
        binding.avatarTivAvatar.load_tioAvatar(null);
        binding.avatarRlContainer.setOnClickListener(null);
        // 消息免打扰
        binding.dndSwitch.setChecked(false);
        binding.dndSwitch.setOnCheckedChangeListener(null);
        // 聊天置顶
        binding.topChatSwitch.setChecked(false);
        binding.topChatSwitch.setOnCheckedChangeListener(null);
        // 清空聊天记录
        binding.clearRlContainer.setOnClickListener(null);
        // 举报用户
        binding.reportRlContainer.setOnClickListener(null);
    }
}
