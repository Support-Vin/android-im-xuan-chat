package com.tiocloud.chat.feature.home.news.mvp;

import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.request.NewsCurrReq;
import com.watayouxiang.httpclient.model.response.NewsTypeDataResp;
import com.watayouxiang.httpclient.model.response.NewsTypeResp;
import com.watayouxiang.httpclient.model.response.BannerCurrResp;

import java.util.ArrayList;
import java.util.List;

public class NewsPresenter extends NewsContract.Presenter {

    int index = 1;
    int type = 1;

    List<NewsTypeResp> list = new ArrayList<>();

    public NewsPresenter(NewsContract.View view) {
        super(new NewsModel(), view);
    }


    @Override
    public void init() {
        getView().initUI();
        updateUIData();
    }

    @Override
    public void updateUIData() {
        List<NewsTypeResp> list = new ArrayList<>();
        list.add(new NewsTypeResp(4, "官方福利"));
//        list.add(new NewsTypeResp(2, "直播排行榜"));
        list.add(new NewsTypeResp(3, "椰子福利"));
        list.add(new NewsTypeResp(1, "现金奖池"));
        getView().upgradeNewsType(list);
//        getModel().getNewsTypeReq().get(new TioCallback<List<NewsTypeResp>>() {
//
//            @Override
//            public void onTioSuccess(List<NewsTypeResp> newsTypeResps) {
//                getView().upgradeNewsType(newsTypeResps);
//            }
//
//            @Override
//            public void onTioError(String msg) {
//                TioToast.showShort(msg);
//            }
//        });
        getModel().getBannerNewsList().get(new TioCallback<BannerCurrResp>() {

            @Override
            public void onTioSuccess(BannerCurrResp newsCurrResp) {
                getView().upgradeBanner(newsCurrResp.getBannerNewsList());
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
    }

    @Override
    public void selectedTab(int type) {
        this.type = type;
        refreshData();
    }

    @Override
    public String getCurrentTabName() {
        String name = "";
        for (int i = 0; i < list.size(); i++) {
            if (type == list.get(i).id) {
                return  list.get(i).name;
            }
        }
        return name;
    }

    @Override
    public void refreshData() {
        index = 1;
        getNewsCurrResp();
    }

    @Override
    public void loadMoreData() {
        ++index;
        getNewsCurrResp();
    }

    private void getNewsCurrResp() {
        getModel().getNewsTypeDataReq(type, 20, index).get(new TioCallback<NewsTypeDataResp>() {
            @Override
            public void onTioSuccess(NewsTypeDataResp resp) {
                boolean firstPage = resp.isFirstPage();
                boolean lastPage = resp.isLastPage();
                ArrayList<DataModel> models = new ArrayList<>();
                if (!resp.records.isEmpty()) {
                    for (NewsTypeDataResp.NewsData item : resp.records) {
                        models.add(new DataModel(item));
                    }
                }
                if (firstPage) {
                    getView().setRefreshData(true, models);
                    if (lastPage) {
                        getView().setLoadMoreData(true, true, null);
                    }
                } else {
                    getView().setLoadMoreData(true, lastPage, models);
                }
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
    }
}
