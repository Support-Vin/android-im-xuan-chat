package com.tiocloud.chat.feature.session.common.adapter.viewholder;

import android.view.View;
import android.widget.TextView;

import com.blankj.utilcode.util.StringUtils;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tiocloud.chat.R;
import com.tiocloud.chat.feature.browser.ShareBean;
import com.tiocloud.chat.feature.browser.TioShareBrowserActivity;
import com.tiocloud.chat.feature.session.common.adapter.MsgAdapter;
import com.tiocloud.chat.feature.session.common.adapter.viewholder.base.MsgBaseViewHolder;
import com.watayouxiang.androidutils.listener.OnSingleClickListener;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;
import com.watayouxiang.httpclient.preferences.HttpCache;
import com.watayouxiang.imclient.model.body.wx.msg.InnerMsgTemplate;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2021/02/23
 *     desc   : 模版消息
 * </pre>
 */
public class MsgTempViewHolder extends MsgBaseViewHolder {

    private TioImageView hiv_img;
    private TextView tv_subtitle;
    private TextView tv_title;

    public MsgTempViewHolder(MsgAdapter adapter) {
        super(adapter);
    }

    @Override
    protected int contentResId() {
        return R.layout.tio_msg_item_temp;
    }

    @Override
    protected void inflateContent() {
        tv_title = findViewById(R.id.tv_title);
        tv_subtitle = findViewById(R.id.tv_subtitle);
        hiv_img = findViewById(R.id.hiv_img);
    }

    @Override
    protected void bindContent(BaseViewHolder holder) {
        resetUI();
        InnerMsgTemplate template = (InnerMsgTemplate) getMessage().getContentObj();
        if (template == null) return;
        initUI(template);
    }

    private void initUI(InnerMsgTemplate template) {
        String title = StringUtils.null2Length0(template.title);
        String subtitle = StringUtils.null2Length0(template.subtitle);
        String img = HttpCache.getResUrl(template.img);
        String url = HttpCache.getResUrl(template.url);

        tv_title.setText(title);
        tv_subtitle.setText(subtitle);
        hiv_img.load_tioAvatar(img);
        getContentContainer().setOnClickListener(new OnSingleClickListener() {
            @Override
            public void onSingleClick(View view) {
                ShareBean shareBean = new ShareBean(title, subtitle, url, img);
                TioShareBrowserActivity.start(getActivity(), shareBean);
            }
        });
    }

    private void resetUI() {
        tv_title.setText("标题...");
        tv_subtitle.setText("副标题...");
        hiv_img.load_tioAvatar(null);
        getContentContainer().setOnClickListener(null);
    }
}
