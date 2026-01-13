package com.watayouxiang.androidutils.widget.animation;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/**
 * 滑动动画工具类
 */
public class SlideAnimation {

    private final static long DURATION = 300;

    /**
     * 从上往下滑入显示View
     *
     * @param view     需要动画的View
     * @param duration 动画时长
     * @param listener 动画监听器
     */
    public static void slideDownShow(View view, long duration, Animation.AnimationListener listener) {
        view.setVisibility(View.VISIBLE);

        // 如果高度为0，尝试测量
        int height = view.getHeight();
        if (height == 0) {
            int widthSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
            int heightSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
            view.measure(widthSpec, heightSpec);
            height = view.getMeasuredHeight();
        }

        // 创建动画
        TranslateAnimation animate = new TranslateAnimation(
                0, 0, -height, 0);
        animate.setDuration(duration);
        animate.setFillAfter(false);

        // 设置监听器
        if (listener != null) {
            animate.setAnimationListener(listener);
        }

        // 开始动画
        view.startAnimation(animate);
    }

    /**
     * 从上往下滑入显示View (默认时长300ms)
     *
     * @param view 需要动画的View
     */
    public static void slideDownShow(View view) {
        slideDownShow(view, DURATION, null);
    }

    /**
     * 向上滑出隐藏View
     *
     * @param view     需要动画的View
     * @param duration 动画时长
     * @param listener 动画监听器
     */
    public static void slideUpHide(View view, long duration, Animation.AnimationListener listener) {

        // 如果高度为0，尝试测量
        int height = view.getHeight();
        if (height == 0) {
            int widthSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
            int heightSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
            view.measure(widthSpec, heightSpec);
            height = view.getMeasuredHeight();
        }


        // 创建动画
        TranslateAnimation animate = new TranslateAnimation(
                0, 0, 0, -height);
        animate.setDuration(duration);
        animate.setFillAfter(false);

        // 设置监听器
        if (listener != null) {
            animate.setAnimationListener(listener);
        }

        // 开始动画
        view.startAnimation(animate);
    }

    /**
     * 向上滑出隐藏View (默认时长300ms)
     *
     * @param view 需要动画的View
     */
    public static void slideUpHide(View view) {
        slideUpHide(view, DURATION, new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                // 动画开始
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                // 动画重复
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                // 动画结束后隐藏View
                view.setVisibility(View.GONE);
            }
        });
    }
}