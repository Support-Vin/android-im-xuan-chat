package com.tiocloud.chat.feature.session.common.adapter.viewholder;

import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.chad.library.adapter.base.BaseViewHolder;
import com.tiocloud.chat.R;
import com.tiocloud.chat.feature.session.common.adapter.MsgAdapter;
import com.tiocloud.chat.feature.session.common.adapter.viewholder.base.MsgBaseViewHolder;
import com.tiocloud.chat.util.StringUtil;
import com.trtc.uikit.livekit.livestream.VideoLiveKit;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;
import com.watayouxiang.imclient.model.body.wx.msg.InnerMsgCard;

/**
 * author : TaoWang
 * date : 2020/4/2
 * desc : 名片
 */
public class MsgCardViewHolder extends MsgBaseViewHolder {

    private TioImageView hiv_avatar;
    private TextView tv_cardType;
    private ImageView iv_cardType;
    private TextView tv_usrName;

    private InnerMsgCard cardData;

    public MsgCardViewHolder(MsgAdapter adapter) {
        super(adapter);
    }

    @Override
    protected int contentResId() {
        return R.layout.tio_msg_item_card;
    }

    @Override
    protected void inflateContent() {
        hiv_avatar = findViewById(R.id.hiv_avatar);
        tv_cardType = findViewById(R.id.tv_cardType);
        iv_cardType = findViewById(R.id.iv_cardType);
        tv_usrName = findViewById(R.id.tv_usrName);
    }

    @Override
    protected void bindContent(BaseViewHolder holder) {
        cardData = (InnerMsgCard) getMessage().getContentObj();
        if (cardData == null) return;
        hiv_avatar.setVisibility(VISIBLE);
        if (cardData.cardtype == 3) {
            hiv_avatar.setVisibility(GONE);
            tv_cardType.setText("直播间分享");
            tv_usrName.setText("房间号"+cardData.bizid+"的直播间");
            iv_cardType.setImageResource(R.drawable.icon_zhibo);
        }else {
            // 名片头像
            hiv_avatar.load_tioMsgCard(cardData.bizavatar);
            // 名片类型
            if (cardData.cardtype == 1) {
                tv_cardType.setText("个人名片");
                iv_cardType.setImageResource(R.drawable.ic_user_card_type_session);
            } else if (cardData.cardtype == 2) {
                tv_cardType.setText("群名片");
                iv_cardType.setImageResource(R.drawable.ic_group_card_type_session);
            }
            // 名片名称
            tv_usrName.setText(StringUtil.nonNull(cardData.bizname));
        }

    }

    @Override
    protected View.OnClickListener onContentClick() {
        return view -> {
            if (cardData == null) return;
            String bizid = cardData.bizid;
            if (cardData.cardtype == 1) {// 个人名片
                getAdapter().getCardPresenter().openP2PCard(view.getContext(), bizid);
            } else if (cardData.cardtype == 2) {// 群名片
                getAdapter().getCardPresenter().openGroupCard(view.getContext(), bizid, String.valueOf(cardData.shareFromUid));
            } else if (cardData.cardtype == 3){
                VideoLiveKit.createInstance(getActivity()).joinLive(cardData.bizid);
            }
        };
    }
}
