package com.trtc.uikit.livekit.livestream.view.anchor.pushing.share;

import android.content.Context;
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

public class GroupAdapter extends BaseQuickAdapter<MailListResp.Group, BaseViewHolder> {

    @Override
    public void setNewData(@Nullable List<MailListResp.Group> data) {
        super.setNewData(data);
    }

    public GroupAdapter(RecyclerView recyclerView) {
        super(R.layout.tio_group_list_item_live);
        Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        recyclerView.setAdapter(this);
        // 添加列头

    }

    @Override
    protected void convert(BaseViewHolder helper, MailListResp.Group item) {
        TioImageView avatar = helper.getView(R.id.hiv_avatar);
        TextView name = helper.getView(R.id.tv_name);
        TextView tv_memberNum = helper.getView(R.id.tv_memberNum);

        // 头像
        avatar.load_tioAvatar(item.avatar);
        // 昵称
        name.setText(StringUtil.nonNull(item.name));
        // 群人数
        tv_memberNum.setText(String.format(Locale.getDefault(), "%d人", item.joinnum));
        // 标志

    }

    // 设置群组个数
    public void setGroupSize(int size) {
        LinearLayout headerLayout = getHeaderLayout();
        int childCount = headerLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = headerLayout.getChildAt(i);

        }
    }
}
