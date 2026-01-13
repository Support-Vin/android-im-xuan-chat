package com.tiocloud.chat.feature.news;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.blankj.utilcode.util.CollectionUtils;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tiocloud.chat.R;
import com.tiocloud.chat.databinding.TioNewsActivityBinding;
import com.tiocloud.chat.feature.news.mvp.NewsContract;
import com.tiocloud.chat.feature.news.mvp.NewsModel;
import com.tiocloud.chat.feature.news.mvp.NewsPresenter;
import com.watayouxiang.androidutils.feature.browser.TioBrowserActivity;
import com.watayouxiang.androidutils.page.MvpLightActivity;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;

import java.util.List;
import java.util.Locale;

public class TioNewsActivity extends MvpLightActivity<NewsPresenter, TioNewsActivityBinding> implements NewsContract.View {

    private MyAdapter listAdapter;

    public static void start(Context context, int type, String title) {
        Intent intent = new Intent(context, TioNewsActivity.class);
        intent.putExtra("type", type);
        intent.putExtra("title", title);
        context.startActivity(intent);
    }

    private String getMyTitle() {
        return getIntent().getStringExtra("title");
    }

    private int getType() {
        return getIntent().getIntExtra("type", 0);
    }

    @Override
    protected View statusBar_holder() {
        return binding.statusBar;
    }

    @Override
    public NewsPresenter newPresenter() {
        return new NewsPresenter(this, getType());
    }

    @Override
    protected int getContentViewId() {
        return R.layout.tio_news_activity;
    }

    @Override
    protected void onStart() {
        super.onStart();
        presenter.init();
    }

    @Override
    public void initView() {
        binding.titleBar.setTitle(getMyTitle());
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        listAdapter = new MyAdapter(null);
        listAdapter.setOnLoadMoreListener(() -> presenter.loadMoreData(), binding.recyclerView);
        binding.recyclerView.setAdapter(listAdapter);
        binding.swipeRefreshLayout.setOnRefreshListener(() -> presenter.refreshData());
    }

    @Override
    public void setRefreshData(boolean ok, List<NewsModel> models) {
        if (ok) {
            listAdapter.setNewData(models);
            if (CollectionUtils.isEmpty(models)) {
                View notDataView = getLayoutInflater().inflate(R.layout.tio_news_list_empty,
                        (ViewGroup) binding.recyclerView.getParent(), false);
                listAdapter.setEmptyView(notDataView);
            }
        }
        binding.swipeRefreshLayout.setRefreshing(false);
    }

    @Override
    public void setLoadMoreData(boolean ok, boolean lastPage, List<NewsModel> models) {
        if (ok) {
            if (models != null) {
                listAdapter.addData(models);
            }
            if (lastPage) {
                listAdapter.loadMoreEnd();
            } else {
                listAdapter.loadMoreComplete();
            }
        } else {
            listAdapter.loadMoreFail();
        }
    }

    private class MyAdapter extends BaseMultiItemQuickAdapter<NewsModel, BaseViewHolder> {


        public MyAdapter(List<NewsModel> data) {
            super(data);
            addItemType(0, R.layout.tio_news_item);
        }

        @SuppressLint("SetTextI18n")
        @Override
        protected void convert(BaseViewHolder helper, NewsModel item) {
            ImageView icon = helper.getView(R.id.iv_icon);
            TioImageView newsImage = helper.getView(R.id.iv_news_image);
            TextView title = helper.getView(R.id.tv_title);
            TextView like = helper.getView(R.id.tv_like);
            icon.setVisibility(View.GONE);


            title.setText("     " + item.data.title);
            newsImage.loadUrl(item.data.image);
            helper.itemView.setOnClickListener(view -> {
                String html = String.format(Locale.US,
                        "<html><head>" +
                                "<meta name='viewport' content='width=device-width,initial-scale=1'/>" +
                                "<style>img{max-width:100%%;height:auto;} " +
                                "body{font-family:-apple-system,Roboto,'Helvetica Neue',Helvetica,Arial,sans-serif;" +
                                "padding:0 0 15px 0;font-size:17px;line-height:1.6;}</style>" +
                                "</head><body>%s</body></html>", item.data.html);
                TioBrowserActivity.start(TioNewsActivity.this, html, item.data.title, true);
            });
        }
    }
}
