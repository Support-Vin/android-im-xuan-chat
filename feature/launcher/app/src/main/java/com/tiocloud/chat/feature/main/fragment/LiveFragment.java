package com.tiocloud.chat.feature.main.fragment;

import com.tiocloud.chat.R;
import com.tiocloud.chat.feature.home.live.LiveListFragment;
import com.tiocloud.chat.feature.home.news.NewsFragment;
import com.tiocloud.chat.feature.main.base.MainTabFragment;
import com.watayouxiang.androidutils.page.TioActivity;

/**
 * author : TaoWang
 * date : 2020-01-10
 * desc : 会话
 * <p>
 */
public class LiveFragment extends MainTabFragment {

    private LiveListFragment fragment;

    @Override
    protected void onInit() {
//        setStatusBarCustom(findViewById(R.id.fl_statusBar));

        fragment = new LiveListFragment();
        fragment.setContainerId(R.id.live_fragment_container);
        TioActivity tioActivity = (TioActivity) getActivity();
        if (tioActivity != null) {
            tioActivity.replaceFragment(fragment);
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
    public void onTabDoubleTap() {
        super.onTabDoubleTap();
    }
}
