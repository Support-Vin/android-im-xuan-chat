package com.tiocloud.chat.feature.main.fragment;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tiocloud.chat.R;
import com.tiocloud.chat.feature.home.chat.ChatFragment;
import com.tiocloud.chat.feature.home.friend.FriendFragment;
import com.tiocloud.chat.feature.home.group.GroupFragment;
import com.tiocloud.chat.feature.main.MainActivity;
import com.tiocloud.chat.feature.main.base.MainTabFragment;
import com.tiocloud.chat.feature.session.p2p.P2PSessionActivity;
import com.tiocloud.chat.widget.popupwindow.HomePopupWindow;
import com.tiocloud.chat.widget.textview.TabUnreadTextView;
import com.tiocloud.newpay.feature.withdraw.mvp.ServiceWithdrawModel;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.db.dao.CurrUserTableCrud;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.request.ConfigReq;
import com.watayouxiang.httpclient.model.response.ConfigResp;
import com.watayouxiang.imclient.event.TioNumEvent;
import com.watayouxiang.imclient.event.TioStateEvent;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * author : TaoWang
 * date : 2020-01-10
 * desc : 会话
 * <p>
 */
public class MainChatNewFragment extends MainTabFragment {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private AppCompatImageView ivMore;
    private String uId;

    @Override
    public boolean isRegisterEvent() {
        return true;
    }

    @Override
    protected void onInit() {
        setStatusBarCustom(findViewById(R.id.fl_statusBar));
        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);
        ivMore = findViewById(R.id.iv_more);

        if (CurrUserTableCrud.curr_isLogin()) {
            ivMore.setVisibility(View.VISIBLE);
            ivMore.setOnClickListener(this::showHomePopupWindow);
        } else {
            ivMore.setVisibility(View.GONE);
        }

        MyFragmentStateAdapter adapter = new MyFragmentStateAdapter(getTioActivity());

        viewPager.setAdapter(adapter);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                setSelectedTabStyle(tab);
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                setUnselectedTabStyle(tab);
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // 重新选中时的操作
            }
        });

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            View customView = getLayoutInflater().inflate(R.layout.chat_tab_item, null);
            TextView tabText = customView.findViewById(R.id.tab_text);
            TabUnreadTextView tabBadge = customView.findViewById(R.id.tv_unread);
            tabBadge.setVisibility(View.GONE);
            tabText.setText(adapter.getPageTitle(position));
            tab.setCustomView(customView);
        }).attach();
        new ConfigReq().get(new TioCallback<ConfigResp>() {
            @Override
            public void onTioSuccess(ConfigResp configResp) {
                if (!TextUtils.isEmpty(configResp.customer_ids)) {
                    uId = configResp.customer_ids.split(",")[0];
                }
            }

            @Override
            public void onTioError(String msg) {

            }
        });
    }

    private void setUnselectedTabStyle(TabLayout.Tab tab) {
        TextView tabTextView = Objects.requireNonNull(tab.getCustomView()).findViewById(R.id.tab_text);
        if (tabTextView != null) {
            tabTextView.setTextColor(Color.parseColor("#2A2424"));
        }
    }

    private void setSelectedTabStyle(TabLayout.Tab tab) {
        TextView tabTextView = Objects.requireNonNull(tab.getCustomView()).findViewById(R.id.tab_text);
        if (tabTextView != null) {
            tabTextView.setTextColor(Color.parseColor("#4E95E6"));
        }
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void attachTabData(ServiceWithdrawModel model) {
        if (uId != null) {
            P2PSessionActivity.active(requireActivity(), uId);
        } else {
            TioToast.showShort("客服id为空");
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onTioNumEvent(TioNumEvent event) {
        updateUnreadNum(event.index, event.num);
    }

    private void updateUnreadNum(int index, int unreadNum) {
        TabUnreadTextView textView = Objects.requireNonNull(Objects.requireNonNull(tabLayout.getTabAt(index))
                .getCustomView()).findViewById(R.id.tv_unread);
        if (textView != null) {
            if (unreadNum > 0) {
                textView.setVisibility(View.VISIBLE);
                textView.setUnread(unreadNum);
            } else {
                textView.setVisibility(View.GONE);
            }
        }

    }

    @Override
    public void onPageShow(int count, boolean isInit) {
        super.onPageShow(count, isInit);
        setStatusBarLightMode(true);
    }

    @Override
    protected void onRefresh() {
        super.onRefresh();
    }

    @Override
    public void onResume() {
        super.onResume();
    }

    @Override
    public void onTabDoubleTap() {
        super.onTabDoubleTap();
    }

    // ====================================================================================
    // 长连接状态
    // ====================================================================================

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onTioStateEvent(TioStateEvent event) {
        switch (event.state) {
            case CONNECTING:
                setAppendTitle("连接中...");
                break;
            case CONNECT:
                setAppendTitle(null);
                break;
            case ERROR:
            case DISCONNECT:
                setAppendTitle("未连接");
                break;
        }
    }

    private HomePopupWindow homePopupWindow;

    private void showHomePopupWindow(View v) {
        if (homePopupWindow == null) {
            homePopupWindow = new HomePopupWindow(v);
        }
        homePopupWindow.show();
    }

    private void setAppendTitle(String append) {

    }

    private class MyFragmentStateAdapter extends FragmentStateAdapter {
        private final List<Fragment> fragmentList = new ArrayList<>();
        private final List<String> fragmentTitleList = new ArrayList<>();

        public MyFragmentStateAdapter(FragmentActivity fragmentActivity) {
            super(fragmentActivity);
            addFragment(new ChatFragment(), "聊天");
            addFragment(new FriendFragment(), "好友");
            addFragment(new GroupFragment(), "群聊");
        }

        @Override
        public Fragment createFragment(int position) {
            return fragmentList.get(position);
        }

        @Override
        public int getItemCount() {
            return fragmentList.size();
        }

        public void addFragment(Fragment fragment, String title) {
            fragmentList.add(fragment);
            fragmentTitleList.add(title);
        }

        public CharSequence getPageTitle(int position) {
            return fragmentTitleList.get(position);
        }

    }

}
