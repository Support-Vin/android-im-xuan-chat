package com.tiocloud.chat.feature.search.curr.friend;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.LayoutRes;
import androidx.annotation.Nullable;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tiocloud.chat.R;
import com.watayouxiang.httpclient.model.response.MailListResp;
import com.tiocloud.chat.util.KeywordUtil;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;

import java.util.List;

/**
 * author : TaoWang
 * date : 2020-02-14
 * desc :
 */
public class FriendListAdapter extends BaseQuickAdapter<MailListResp.Friend, BaseViewHolder> {

    @LayoutRes
    public static int layoutResId = R.layout.tio_search_friend_item;
    private final String keyWord;

    public FriendListAdapter(@Nullable List<MailListResp.Friend> data, String keyWord) {
        super(layoutResId, data);
        this.keyWord = keyWord;
    }

    @Override
    protected void convert(BaseViewHolder helper, MailListResp.Friend item) {
        setItemData(helper, item, keyWord);
    }

    public static void setItemData(BaseViewHolder helper, MailListResp.Friend item, String keyWord) {
        if (keyWord == null) keyWord = "";

        TioImageView hiv_avatar = helper.getView(R.id.hiv_avatar);
        TextView tv_name = helper.getView(R.id.tv_name);
        TextView tv_subtitle = helper.getView(R.id.tv_subtitle);
        hiv_avatar.load_tioAvatar(item.avatar);

        // 标题、副标题
        /// 获取文案
        String title = null;
        String subtitle = null;
        if (!TextUtils.isEmpty(item.remarkname) && !TextUtils.isEmpty(item.nick)) {
            title = item.remarkname;
            subtitle = item.nick;
        } else if (!TextUtils.isEmpty(item.nick)) {
            title = item.nick;
        }
        /// 设置文案
        tv_name.setText(title != null
                ? KeywordUtil.matcherSearchTitle(Color.parseColor("#FF4C94FF"), title, keyWord)
                : "");
        tv_subtitle.setText(subtitle != null
                ? KeywordUtil.matcherSearchTitle(Color.parseColor("#FF4C94FF"), "昵称: " + subtitle, keyWord)
                : "");
        // 设置可见性
        tv_name.setVisibility(TextUtils.isEmpty(tv_name.getText()) ? View.GONE : View.VISIBLE);
        tv_subtitle.setVisibility(TextUtils.isEmpty(tv_subtitle.getText()) ? View.GONE : View.VISIBLE);
    }
}
