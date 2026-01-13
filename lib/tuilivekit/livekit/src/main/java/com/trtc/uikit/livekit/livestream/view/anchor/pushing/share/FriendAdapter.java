package com.trtc.uikit.livekit.livestream.view.anchor.pushing.share;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.trtc.uikit.livekit.R;
import com.trtc.uikit.livekit.component.audiencelist.service.StringUtil;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;
import com.watayouxiang.httpclient.model.response.MailListResp;

import java.util.List;
import java.util.Locale;

public class FriendAdapter extends BaseQuickAdapter<MailListResp.Friend, BaseViewHolder> {

    @Override
    public void setNewData(@Nullable List<MailListResp.Friend> data) {
        super.setNewData(data);
    }

    public FriendAdapter(RecyclerView recyclerView) {
        super(R.layout.tio_invite_member_item_live);
        Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(this);
        // 添加列头

    }

    @Override
    protected void convert(BaseViewHolder helper, MailListResp.Friend item) {
        TioImageView hiv_avatar = helper.getView(R.id.hiv_avatar);
        TextView tv_name = helper.getView(R.id.tv_name);
        TextView tv_subtitle = helper.getView(R.id.tv_subtitle);

        // 头像
        hiv_avatar.load_tioAvatar(item.avatar);
        // 昵称
        String name = item.remarkname;
        if (TextUtils.isEmpty(name)) {
            name = item.nick;
        }
        tv_name.setText(name);

        tv_subtitle.setVisibility(View.GONE);


    }

}
