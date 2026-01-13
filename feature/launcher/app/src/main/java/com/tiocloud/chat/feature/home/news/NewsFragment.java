package com.tiocloud.chat.feature.home.news;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.CollectionUtils;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.google.android.material.tabs.TabLayout;
import com.tiocloud.chat.R;
import com.tiocloud.chat.databinding.TioNewsFragmentBinding;
import com.tiocloud.chat.feature.home.news.adapter.BannerAdapter;
import com.tiocloud.chat.feature.details.TioNewsDetailsActivity;
import com.tiocloud.chat.feature.home.news.mvp.DataModel;
import com.tiocloud.chat.feature.home.news.mvp.NewsContract;
import com.tiocloud.chat.feature.home.news.mvp.NewsPresenter;
import com.watayouxiang.androidutils.page.TioFragment;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;
import com.watayouxiang.httpclient.model.response.NewsTypeDataResp;
import com.watayouxiang.httpclient.model.response.NewsTypeResp;
import com.watayouxiang.httpclient.model.response.BannerCurrResp;
import com.youth.banner.indicator.CircleIndicator;

import java.util.List;
import java.util.Locale;
import java.util.Objects;


/**
 * author : TaoWang
 * date : 2020-02-03
 * desc :
 */
public class NewsFragment extends TioFragment implements NewsContract.View {

    private NewsPresenter presenter;
    private TioNewsFragmentBinding binding;
    private MyAdapter listAdapter;


    private void setSelectedTabStyle(TabLayout.Tab tab) {
        TextView tabTextView = Objects.requireNonNull(tab.getCustomView()).findViewById(R.id.tab_text);
        if (tabTextView != null) {
            tabTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
            tabTextView.setTextColor(Color.parseColor("#6FE1EC")); // 设置选中标签的文本颜色
            tabTextView.setTypeface(null, Typeface.BOLD); // 设置字体加粗
        }
    }

    private void setUnselectedTabStyle(TabLayout.Tab tab) {
        TextView tabTextView = Objects.requireNonNull(tab.getCustomView()).findViewById(R.id.tab_text);
        if (tabTextView != null) {
            tabTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            tabTextView.setTextColor(Color.parseColor("#AFB2B7")); // 设置未选中标签的文本颜色
            tabTextView.setTypeface(null, Typeface.NORMAL); // 设置字体为正常
        }
    }

    @Override
    public void initUI() {
        binding.banner.setIndicator(new CircleIndicator(getContext())).setLoopTime(3000).addBannerLifecycleObserver(this);
        binding.tbModel.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                presenter.selectedTab(tab.getId());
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
        listAdapter = new MyAdapter(null);
        listAdapter.setOnLoadMoreListener(() -> presenter.loadMoreData(), binding.rvNews);
        binding.rvNews.setAdapter(listAdapter);
        binding.rvNews.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        binding.swipeRefreshLayout.setOnRefreshListener(() -> presenter.refreshData());
        listAdapter.setOnItemClickListener((adapter, view, position) -> {

            NewsTypeDataResp.NewsData news = Objects.requireNonNull(listAdapter.getItem(position)).data;
            String html = String.format(Locale.US, "<html><head>" + "<meta name='viewport' content='width=device-width,initial-scale=1'/>" + "<style>img{max-width:100%%;height:auto;} " + "body{font-family:-apple-system,Roboto,'Helvetica Neue',Helvetica,Arial,sans-serif;" + "padding:0 0 15px 0;font-size:17px;line-height:1.6;}</style>" + "</head><body>%s</body></html>", news.content);
//            TioBrowserActivity.start(getContext(), html, news.title, true);
            TioNewsDetailsActivity.start(getContext(),
                    news.image,
                    presenter.getCurrentTabName(),
                    news.title,
                    html,
                    news.link,
                    news.getFormattedUpdateTime());
        });
    }


    @Override
    public void upgradeBanner(List<BannerCurrResp.BannerNews> bannerNewsList) {
        BannerAdapter adapter = new BannerAdapter(bannerNewsList);
        binding.banner.setAdapter(adapter);
        adapter.setOnItemClickListener(bannerNews -> {
            TioToast.showShort(bannerNews.imageUrl);
        });
    }

    @Override
    public void upgradeNewsType(List<NewsTypeResp> newsTypeList) {
        for (NewsTypeResp resp : newsTypeList) {
            TabLayout.Tab tab = binding.tbModel.newTab();
            tab.setCustomView(R.layout.custom_tab_item);
            TextView tabTextView = Objects.requireNonNull(tab.getCustomView()).findViewById(R.id.tab_text);
            tabTextView.setText(resp.name);
            tab.setId(resp.id);
            binding.tbModel.addTab(tab);
        }
    }

    @Override
    public void setRefreshData(boolean ok, List<DataModel> data) {
        if (ok) {
            listAdapter.setNewData(data);
            if (CollectionUtils.isEmpty(data)) {
                View notDataView = getLayoutInflater().inflate(R.layout.tio_news_list_empty, (ViewGroup) binding.rvNews.getParent(), false);
                listAdapter.setEmptyView(notDataView);
            }
        }
        binding.swipeRefreshLayout.setRefreshing(false);
    }

    @Override
    public void setLoadMoreData(boolean ok, boolean lastPage, List<DataModel> data) {
        if (ok) {
            if (data != null) {
                listAdapter.addData(data);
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


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = DataBindingUtil.inflate(inflater, R.layout.tio_news_fragment, container, false);
        return binding.getRoot();
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        presenter = new NewsPresenter(this);
        presenter.init();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        presenter.detachView();
    }

    public void onRefresh() {

    }

    private static class MyAdapter extends BaseMultiItemQuickAdapter<DataModel, BaseViewHolder> {

        public MyAdapter(List<DataModel> data) {
            super(data);
            addItemType(0, R.layout.tio_news_item);
        }

        @SuppressLint("SetTextI18n")
        @Override
        protected void convert(BaseViewHolder helper, DataModel item) {
            ImageView icon = helper.getView(R.id.iv_icon);
            TioImageView newsImage = helper.getView(R.id.iv_news_image);
            TextView title = helper.getView(R.id.tv_title);
            TextView like = helper.getView(R.id.tv_like);

            NewsTypeDataResp.NewsData news = item.data;
            title.setText("     " + news.title);
            newsImage.loadUrl(news.image);
            int position = getParentPosition(item);
            if (position == 0) {
                icon.setVisibility(View.VISIBLE);
                icon.setImageResource(R.drawable.ic_news_one);
            } else if (position == 1) {
                icon.setVisibility(View.VISIBLE);
                icon.setImageResource(R.drawable.ic_news_tow);
            } else if (position == 2) {
                icon.setVisibility(View.VISIBLE);
                icon.setImageResource(R.drawable.ic_news_three);
            } else {
                icon.setVisibility(View.GONE);
                title.setText(news.title);
            }
        }
    }

    private static class SpacesItemDecoration extends RecyclerView.ItemDecoration {
        private final int horizontalSpace;
        private final int verticalSpace;

        public SpacesItemDecoration(int horizontalSpace, int verticalSpace) {
            this.horizontalSpace = horizontalSpace;
            this.verticalSpace = verticalSpace;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            outRect.left = horizontalSpace;
            outRect.right = horizontalSpace;
            outRect.bottom = verticalSpace;
//            outRect.top = verticalSpace;
        }
    }
}
