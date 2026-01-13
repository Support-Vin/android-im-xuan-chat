package com.tiocloud.chat.feature.user.detail.feature.friend;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;

import com.blankj.utilcode.util.BarUtils;
import com.blankj.utilcode.util.StringUtils;
import com.tiocloud.chat.R;
import com.tiocloud.chat.constant.TioExtras;
import com.tiocloud.chat.databinding.TioFriendInfoFragmentBinding;
import com.tiocloud.chat.feature.session.p2p.P2PSessionActivity;
import com.tiocloud.chat.feature.user.detail.feature.friend.mvp.FriendDetailContract;
import com.tiocloud.chat.feature.user.detail.feature.friend.mvp.FriendDetailPresenter;
import com.tiocloud.chat.util.TioImageBrowser;
import com.watayouxiang.androidutils.page.TioFragment;
import com.watayouxiang.db.dao.CurrUserTableCrud;
import com.watayouxiang.httpclient.model.response.UserInfoResp;

import java.util.Locale;

/**
 * author : TaoWang
 * date : 2020-02-21
 * desc :
 * 好友 - 信息详情页
 */
public class FriendDetailFragment extends TioFragment implements FriendDetailContract.View {

    private FriendDetailPresenter presenter;
    private TioFriendInfoFragmentBinding binding;

    public static TioFragment create(@NonNull String uid) {
        FriendDetailFragment fragment = new FriendDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString(TioExtras.EXTRA_USER_ID, uid);
        fragment.setArguments(bundle);
        return fragment;
    }

    @NonNull
    public String getUid() {
        return getArguments().getString(TioExtras.EXTRA_USER_ID);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.tio_friend_info_fragment, container, false);
        return binding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        presenter = new FriendDetailPresenter(this);
        presenter.init();
    }

    @Override
    public void onStart() {
        super.onStart();
        presenter.reqUserInfo();
    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        presenter.detachView();
    }

    @Override
    public void initViews() {
        BarUtils.setStatusBarLightMode(requireActivity(), false);
        BarUtils.setStatusBarCustom(binding.flStatusBar);
        // 头像
        binding.hivAvatar.load_tioAvatar(null);
        // 名称
        binding.tvRemarkOrName.setText("");
        // 备注名
        binding.tvRemarkSubtitle.setText("");
        binding.tvRemarkSubtitle.setOnClickListener(view -> presenter.doModifyRemarkName(view.getContext(), getUid()));
        // 昵称
        binding.tvNickSubtitle.setText("");
        // 地址
        binding.tvAddressSubtitle.setText("");
        // 签名
        binding.containerSign.setVisibility(View.GONE);
        binding.tvSignSubtitle.setText("");
        // 删除好友
        if (CurrUserTableCrud.curr_isAdmin()) {
            binding.tvDeleteFriend.setVisibility(View.VISIBLE);
            binding.tvDeleteFriend.setOnClickListener(view -> presenter.doDelFriend(view));
        } else {
            binding.tvDeleteFriend.setVisibility(View.GONE);
        }
        // 聊天
        binding.tvP2pTalk.setOnClickListener(view1 -> P2PSessionActivity.active(getTioActivity(), getUid()));
    }

    @Override
    public void onUserInfoResp(UserInfoResp resp) {
        // 头像
        binding.hivAvatar.load_tioAvatar(resp.avatar);
        TioImageBrowser.getInstance().clickViewShowPic(binding.hivAvatar, resp.avatar);
        // 名称
        String remarkOrName = StringUtils.null2Length0(resp.nick);
        if (!TextUtils.isEmpty(resp.remarkname)) {
            remarkOrName = resp.remarkname;
        }
        binding.tvRemarkOrName.setText(remarkOrName);
        // 备注名
        binding.tvRemarkSubtitle.setText(StringUtils.null2Length0(resp.remarkname));
        // 昵称
        binding.tvNickSubtitle.setText(StringUtils.null2Length0(resp.nick));
        // 地址
        binding.tvAddressSubtitle.setText(String.format(Locale.getDefault(), "%s %s", resp.country, resp.city));
        // 签名
        if (!TextUtils.isEmpty(resp.sign)) {
            binding.containerSign.setVisibility(View.VISIBLE);
            binding.tvSignSubtitle.setText(resp.sign);
        } else {
            binding.containerSign.setVisibility(View.GONE);
        }
    }
}
