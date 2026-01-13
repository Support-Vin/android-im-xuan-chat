package com.tiocloud.chat.feature.group.card.fragment.adapter;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;

import com.blankj.utilcode.util.ResourceUtils;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tiocloud.chat.R;
import com.tiocloud.chat.feature.group.card.fragment.adapter.model.MultiModel;
import com.tiocloud.chat.feature.group.card.fragment.adapter.model.MultiType;
import com.tiocloud.chat.util.KeywordUtil;
import com.tiocloud.chat.util.StringUtil;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;
import com.watayouxiang.httpclient.model.response.MailListResp;
import com.watayouxiang.httpclient.model.vo.GroupRoleEnum;

import java.util.Locale;

/**
 * author : TaoWang
 * date : 2020/2/25
 * desc :
 */
public class SelectGroupAdapter extends BaseMultiItemQuickAdapter<MultiModel, BaseViewHolder> implements BaseQuickAdapter.OnItemClickListener {
    private String keyWord;

    public SelectGroupAdapter() {
        super(null);
        addItemType(MultiType.GROUP.value, R.layout.tio_select_group_item);
        setOnItemClickListener(this);
    }

    // ====================================================================================
    // ui
    // ====================================================================================

    @Override
    protected void convert(BaseViewHolder helper, MultiModel item) {
        if (item.type == MultiType.GROUP) {
            convertGroup(helper, item.group);
        }
    }

    private void convertGroup(BaseViewHolder helper, MailListResp.Group item) {
        TioImageView avatar = helper.getView(R.id.hiv_avatar);
        TextView name = helper.getView(R.id.tv_name);
        TextView tv_memberNum = helper.getView(R.id.tv_memberNum);
        TextView tv_desc = helper.getView(R.id.tv_desc);

        // 群头像
        avatar.load_tioAvatar(item.avatar);
        // 群名
        name.setText(KeywordUtil.matcherSearchTitle(
                Utils.getApp().getResources().getColor(R.color.blue_4c94ff),
                StringUtil.nonNull(item.name),
                keyWord));
        // 群人数
        tv_memberNum.setText(String.format(Locale.getDefault(), "%d人", item.joinnum));
        tv_desc.setText(String.format(Locale.getDefault(), "%s", "fxj87n3p"));
        tv_desc.setVisibility(View.INVISIBLE);
        // 标志
        Drawable drawableLeft = null;
        GroupRoleEnum groupRoleEnum = item.getGroupRoleEnum();
        if (groupRoleEnum == GroupRoleEnum.OWNER) {
            drawableLeft = ResourceUtils.getDrawable(R.drawable.tio_ic_group_owner);
        } else if (groupRoleEnum == GroupRoleEnum.MGR) {
            drawableLeft = ResourceUtils.getDrawable(R.drawable.tio_ic_group_mgr);
        }
        if (drawableLeft != null) {
            drawableLeft.setBounds(0, 0, drawableLeft.getMinimumWidth(), drawableLeft.getMinimumHeight());

        }
        tv_memberNum.setCompoundDrawables(drawableLeft, null, null, null);
    }

    public void setKeyWord(String keyWord) {
        this.keyWord = keyWord;
    }

    // ====================================================================================
    // 点击事件
    // ====================================================================================

    @Override
    public void onItemClick(BaseQuickAdapter adapter, View view, int position) {
        MultiModel multiModel = getData().get(position);
        if (multiModel.type == MultiType.GROUP) {
            MailListResp.Group group = multiModel.group;
            onClickGroupItem(group);
        }
    }

    protected void onClickGroupItem(MailListResp.Group group) {

    }

}
