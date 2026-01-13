package com.tiocloud.chat.feature.details;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;

import com.tiocloud.chat.R;
import com.tiocloud.chat.databinding.TioNewsDetailsActivityBinding;
import com.tiocloud.chat.feature.details.mvp.Contract;
import com.tiocloud.chat.feature.details.mvp.Presenter;
import com.watayouxiang.androidutils.feature.browser.TioBrowserActivity;
import com.watayouxiang.androidutils.page.MvpLightActivity;

public class TioNewsDetailsActivity extends MvpLightActivity<Presenter, TioNewsDetailsActivityBinding> implements Contract.View {
    private static final String TITLE = "TITLE";
    private static final String IMAGE_URL = "IMAGE_URL";
    private static final String CONTENT = "CONTENT";
    private static final String LINK = "LINK";
    private static final String CONTENT_TITLE = "CONTENT_TITLE";
    private static final String TIME = "TIME";

    public static void start(Context context, String image, String title, String contentTitle, String content, String link, String time) {
        Intent starter = new Intent(context, TioNewsDetailsActivity.class);
        starter.putExtra(TITLE, title);
        starter.putExtra(IMAGE_URL, image);
        starter.putExtra(CONTENT, content);
        starter.putExtra(LINK, link);
        starter.putExtra(CONTENT_TITLE, contentTitle);
        starter.putExtra(TIME, time);
        context.startActivity(starter);
    }

    private String getTime() {
        return getIntent().getStringExtra(TIME);
    }

    private String getContentTitle() {
        return getIntent().getStringExtra(CONTENT_TITLE);
    }

    private String getTitleStr() {
        return getIntent().getStringExtra(TITLE);
    }

    private String getImageUrl() {
        return getIntent().getStringExtra(IMAGE_URL);
    }

    private String getContent() {
        return getIntent().getStringExtra(CONTENT);
    }

    private String getLink() {
        return getIntent().getStringExtra(LINK);
    }

    @Override
    protected View statusBar_holder() {
        return binding.statusBar;
    }

    @Override
    protected Integer statusBar_color() {
        return super.statusBar_color();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding.browser.releaseRes();
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        presenter.init();
    }

    @Override
    public Presenter newPresenter() {
        return new Presenter(this);
    }

    @Override
    protected int getContentViewId() {
        return R.layout.tio_news_details_activity;
    }

    @Override
    public void resetUI() {
        binding.tvNewsTitle.setText(getContentTitle());
//        binding.titleBar.setTitle(getTitleStr());
        binding.titleBar.setTitle(getContentTitle());
        binding.ivNewsImage.loadUrl(getImageUrl());
        binding.tvNewsTime.setText(getTime());
        binding.browser.getSettings().setTextZoom(100);
        binding.browser.loadDataWithBaseURL(null, getContent(), "text/html", "utf-8", null);
        binding.gradientButton.setOnClickListener(v -> {
            TioBrowserActivity.start(this, getLink(), getContentTitle(), false);
        });
    }
}
