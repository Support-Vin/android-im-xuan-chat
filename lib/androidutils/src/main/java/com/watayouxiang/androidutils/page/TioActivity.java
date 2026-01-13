package com.watayouxiang.androidutils.page;

import android.os.Bundle;

import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;

/**
 * author : TaoWang
 * date : 2020-02-06
 * desc : Activity 栈管理
 */
public abstract class TioActivity extends BaseActivity {

    @Override
    public TioActivity getActivity() {
        return this;
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 设置window背景色
        Integer backgroundColor = background_color();
        if (backgroundColor != null) {
            setBackgroundColor(backgroundColor);
        }
    }

    // ====================================================================================
    // background
    // ====================================================================================

    @ColorInt
    protected Integer background_color() {
        return null;
    }

}
