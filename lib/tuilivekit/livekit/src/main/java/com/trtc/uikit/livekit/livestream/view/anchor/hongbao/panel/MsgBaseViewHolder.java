package com.trtc.uikit.livekit.livestream.view.anchor.hongbao.panel;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.blankj.utilcode.util.ClickUtils;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.StringUtils;
import com.chad.library.adapter.base.BaseViewHolder;
import com.trtc.uikit.livekit.R;
import com.watayouxiang.androidutils.recyclerview.RecyclerViewHolder;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;

/**
 * author : TaoWang
 * date : 2019-12-30
 * desc : 基本Holder
 */
public abstract class MsgBaseViewHolder extends RecyclerViewHolder<MsgAdapter, BaseViewHolder, TioMsg> {

    private static final int leftContentBgId = R.drawable.bubble_left;
    private static final int rightContentBgId = R.drawable.bubble_right;

    private View view;
    private Context context;
    private TioMsg message;

    private FrameLayout contentContainer;

    @Nullable
    public Activity getActivity() {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public Context getContext() {
        return context;
    }

    public TioMsg getMessage() {
        return message;
    }

    // ==============================================================================
    // create
    // ==============================================================================

    public MsgBaseViewHolder(MsgAdapter adapter) {
        super(adapter);
    }

    @Override
    public void convert(BaseViewHolder holder, TioMsg data, int position, boolean isScrolling) {
        view = holder.getConvertView();
        context = holder.itemView.getContext();
        message = data;

        inflate();
        refresh(holder);
    }

    private void inflate() {
        // 内容
        contentContainer = findViewById(R.id.message_item_content);

        // 避免多次填充布局
        int contentResId;
        if (contentContainer.getChildCount() == 0 && (contentResId = contentResId()) != 0) {
            View.inflate(view.getContext(), contentResId, contentContainer);
        }
        inflateContent();
    }

    private void refresh(BaseViewHolder holder) {
        setContent();
        bindContent(holder);
    }

    // ====================================================================================
    // init
    // ====================================================================================


    private void setContent() {
        if (isShowContentBg()) {
            if (message.isSendMsg()) {
                contentContainer.setBackgroundResource(rightContentBgId);
                contentContainer.setPadding(SizeUtils.dp2px(10), SizeUtils.dp2px(8), SizeUtils.dp2px(15), SizeUtils.dp2px(8));
            } else {
                contentContainer.setBackgroundResource(leftContentBgId);
                contentContainer.setPadding(SizeUtils.dp2px(15), SizeUtils.dp2px(8), SizeUtils.dp2px(10), SizeUtils.dp2px(8));
            }
        }
        contentContainer.setOnClickListener(onContentClick());
        contentContainer.setOnLongClickListener(onContentLongClick());
    }


    // ==============================================================================
    // avatar
    // ==============================================================================

    protected View.OnClickListener onAvatarClicked() {
        return getAdapter().onAvatarClick(getMessage());
    }

    protected View.OnLongClickListener onAvatarLongClick() {
        return new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                return getAdapter().onAvatarLongClick(v, getMessage());
            }
        };
    }

    // ==============================================================================
    // content
    // ==============================================================================

    protected abstract int contentResId();

    protected abstract void inflateContent();

    protected abstract void bindContent(BaseViewHolder holder);

    protected boolean isShowContentBg() {
        return false;
    }

    protected View.OnClickListener onContentClick() {
        return null;
    }

    protected View.OnLongClickListener onContentLongClick() {
        return view -> {
            showAttachView(view, null);
            return true;
        };
    }

    public FrameLayout getContentContainer() {
        return contentContainer;
    }

    // ==============================================================================
    // 拓展
    // ==============================================================================

    @SuppressWarnings("unchecked")
    protected <T extends View> T findViewById(int id) {
        return (T) view.findViewById(id);
    }

    /**
     * 显示消息粘附视图
     *
     * @param attachView 粘附于哪个 view
     * @param copyText   复制的 text
     */
    protected void showAttachView(@NonNull View attachView, @Nullable String copyText) {
        TioMsg msg = getMessage();

        // 弹窗
        Context context = attachView.getContext();
        /*if (context instanceof Activity) {
            new SessionMsgDialog((Activity) context)
                    // 复制
                    .setCopyData(copyText)
                    // 消息撤回
                    .setWithdrawData(msg)
                    // 消息删除
                    .setDeleteData(msg)
                    // 消息转发
                    .setForwardData(msg)
                    // 举报
                    .setComplaintData(msg)
                    // 显示
                    .show_canceledOnTouchOutside(attachView.getContext());
        }*/
    }
}
