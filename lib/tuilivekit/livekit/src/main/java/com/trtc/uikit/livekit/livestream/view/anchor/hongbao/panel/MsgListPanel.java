package com.trtc.uikit.livekit.livestream.view.anchor.hongbao.panel;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.ThreadUtils;
import com.trtc.uikit.livekit.R;
import com.watayouxiang.androidutils.recyclerview.BaseFetchLoadAdapter;

import java.util.ArrayList;
import java.util.List;

/**
 * author : TaoWang
 * date : 2019-12-27
 * desc :
 */
public class MsgListPanel implements MsgListProxy {
    // container
    private final SessionContainer container;

    // message list
    private RecyclerView recyclerView;
    private List<TioMsg> items;
    private MsgAdapter adapter;

    public MsgListPanel(SessionContainer container) {
        this.container = container;
        initListView();
    }

    private void initListView() {
        // list
        recyclerView = container.rootView.findViewById(R.id.messageListView);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.requestDisallowInterceptTouchEvent(true);
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                if (newState != RecyclerView.SCROLL_STATE_IDLE) {
                    //container.proxy.collapseInputPanel();
                }
            }
        });
        recyclerView.setOverScrollMode(View.OVER_SCROLL_NEVER);

        // adapter
        items = new ArrayList<>();
        adapter = new MsgAdapter(recyclerView, items, container.chatLinkId) {
            @Override
            public boolean onAvatarLongClick(View v, TioMsg msg) {
                return true;
            }

            @Override
            public View.OnClickListener onAvatarClick(TioMsg msg) {
                return null;
            }
        };
        recyclerView.setAdapter(adapter);

    }

    public void release() {
        if (adapter != null) {
            adapter.release();
            adapter = null;
        }
    }

    // ====================================================================================
    // MsgListProxy
    // ====================================================================================

    @Override
    public void sendMsg(TioMsg message) {
        adapter.appendData(message);
    }

    @Override
    public void deleteMsg(long mid) {
        adapter.deleteMsgByMid(mid);
    }

    @Override
    public void clearList() {
        adapter.clearData();
    }

    @Override
    public void fetchMoreEnd(List<TioMsg> msgList) {
        adapter.fetchMoreEnd(msgList, true);
    }

    @Override
    public void fetchMoreComplete(List<TioMsg> msgList) {
        adapter.fetchMoreComplete(msgList);
    }

    @Override
    public void readAllMsg() {
        adapter.readAllMsg();
    }

    @Override
    public void scrollToBottom() {
        recyclerView.scrollToPosition(adapter.getBottomDataPosition());
    }

    @Override
    public void scrollToBottomDelayed() {
        ThreadUtils.getMainHandler().postDelayed(this::scrollToBottom, 200);
    }

    @Override
    public void setOnFetchMoreListener(BaseFetchLoadAdapter.RequestFetchMoreListener requestFetchMoreListener) {
        adapter.setOnFetchMoreListener(requestFetchMoreListener);
    }

    @Override
    public void handleApplyMsg(String mid) {
        try {
            long _mid = Long.parseLong(mid);
            adapter.handleApplyMsg(_mid);
        } catch (Exception ignored) {
        }
    }
}
