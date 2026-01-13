package com.tiocloud.chat.feature.main.model;

import com.tiocloud.chat.R;
import com.tiocloud.chat.feature.main.fragment.LiveFragment;
import com.tiocloud.chat.feature.main.fragment.MainChatNewFragment;
import com.tiocloud.chat.feature.main.fragment.MainNewsFragment;
import com.tiocloud.chat.widget.reference.reminder.ReminderId;
import com.tiocloud.chat.feature.main.base.MainTabFragment;
import com.tiocloud.chat.feature.main.fragment.MainUserFragment;

public enum MainTab {
    NEWS(0, ReminderId.NEWS, MainNewsFragment.class, R.string.news, R.drawable.tio_main_news_selector, R.layout.tio_main_news_fragment),
    CHAT(1, ReminderId.CHAT, MainChatNewFragment.class, R.string.talk, R.drawable.tio_main_chats_selector, R.layout.tio_main_chat_new_fragment),
    LIVE(2, ReminderId.LIVE, LiveFragment.class, R.string.group_live, R.drawable.tio_main_live_selector, R.layout.tio_main_live_fragment),
    USER(3, ReminderId.USER, MainUserFragment.class, R.string.mine, R.drawable.tio_main_user_selector, R.layout.tio_main_user_fragment);

    public final int tabIndex;
    public final int reminderId;
    public final Class<? extends MainTabFragment> clazz;
    public final int titleId;
    public final int iconId;
    public final int layoutId;

    MainTab(int index, int reminderId, Class<? extends MainTabFragment> clazz, int titleId, int iconId, int layoutId) {
        this.tabIndex = index;
        this.reminderId = reminderId;
        this.clazz = clazz;
        this.titleId = titleId;
        this.iconId = iconId;
        this.layoutId = layoutId;
    }

    public static MainTab fromReminderId(int reminderId) {
        for (MainTab value : MainTab.values()) {
            if (value.reminderId == reminderId) {
                return value;
            }
        }
        return null;
    }

    public static MainTab fromTabIndex(int tabIndex) {
        for (MainTab value : MainTab.values()) {
            if (value.tabIndex == tabIndex) {
                return value;
            }
        }
        return null;
    }
}
