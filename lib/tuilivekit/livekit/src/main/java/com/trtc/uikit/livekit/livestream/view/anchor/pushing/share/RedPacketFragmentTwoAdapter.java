package com.trtc.uikit.livekit.livestream.view.anchor.pushing.share;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/09
 *     desc   :
 * </pre>
 */
public class RedPacketFragmentTwoAdapter extends FragmentPagerAdapter {
    private final String[] titles;
    private final Fragment[] fragments;

    public RedPacketFragmentTwoAdapter(FragmentManager fm, Fragment[] fragment) {
        super(fm);
        titles = new String[]{"好友", "群聊"};
        fragments = fragment;
    }


    @NonNull
    @Override
    public Fragment getItem(int position) {
        return fragments[position];
    }

    @Override
    public int getCount() {
        return fragments.length;
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        return titles[position];
    }
}
