package com.tiocloud.chat.feature.main.fragment;

import android.graphics.Color;
import android.view.View;

import com.tiocloud.chat.R;
//import com.tiocloud.chat.feature.home.news.NewsFragment;
import com.tiocloud.chat.feature.home.news.NewsFragment;
import com.tiocloud.chat.feature.main.base.MainTabFragment;
import com.watayouxiang.androidutils.page.TioActivity;

/**
 * author : TaoWang
 * date : 2020-01-10
 * desc : 会话
 * <p>
 * tabData: {@link com.tiocloud.chat.feature.main.model.MainTab#NEWS}
 */
public class MainNewsFragment extends MainTabFragment {

    private NewsFragment fragment;

    @Override
    protected void onInit() {
        setStatusBarCustom(findViewById(R.id.fl_statusBar));

        fragment = new NewsFragment();
        fragment.setContainerId(R.id.news_fragment_container);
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
        if (fragment != null) {
            fragment.onRefresh();
        }
    }

    @Override
    public void onTabDoubleTap() {
        super.onTabDoubleTap();
    }
}
