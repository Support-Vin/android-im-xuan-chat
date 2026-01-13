package com.trtc.uikit.livekit.livestream.view.anchor.hongbao.panel;


import com.trtc.uikit.livekit.R;

import java.util.HashMap;

public class MsgViewHolderFactory {
    private static final HashMap<TioMsgType, Class<? extends MsgBaseViewHolder>> mViewHolders = new HashMap<>();

    static {
        mViewHolders.put(TioMsgType.unknown, MsgUnknownViewHolder.class);
        mViewHolders.put(TioMsgType.text, MsgTextViewHolder.class);
        /*if (TioWallet.getWallet() instanceof PayEaseWallet) {// 易支付
            mViewHolders.put(TioMsgType.redPaper, MsgRedPaperViewHolder.class);
        } *//*else if (TioWallet.getWallet() instanceof NewPayWallet) {// 新生支付
            mViewHolders.put(TioMsgType.redPaper, MsgRedPaperViewHolder2.class);
        }*/
    }

    public static int getLayoutResId() {
        return R.layout.message_item;
    }

    public static HashMap<TioMsgType, Class<? extends MsgBaseViewHolder>> getViewHolders() {
        return mViewHolders;
    }

    public static int getViewType(TioMsg message) {
        TioMsgType msgType = message.getMsgType();
        if (msgType == null) {
            msgType = TioMsgType.unknown;
        }
        Class<? extends MsgBaseViewHolder> viewHolder = mViewHolders.get(msgType);
        if (viewHolder == null) {
            msgType = TioMsgType.unknown;
        }
        return msgType.getValue();
    }
}
