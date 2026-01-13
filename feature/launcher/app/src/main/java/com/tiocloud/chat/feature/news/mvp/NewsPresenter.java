package com.tiocloud.chat.feature.news.mvp;

import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.request.NewsCurrReq;
import com.watayouxiang.httpclient.model.response.NewsCurrResp;

import java.util.ArrayList;

public class NewsPresenter extends NewsContract.Presenter {

    private int index = 0;
    private int type;

    public NewsPresenter(NewsContract.View view, int type) {
        super(null, view);
        this.type = type;
    }

    @Override
    public void init() {
        getView().initView();
        loadMoreData();
    }

    @Override
    public void refreshData() {
        index = 1;
        getNewsCurrResp(index);
    }

    @Override
    public void loadMoreData() {

        getNewsCurrResp(++index);
    }

    private void getNewsCurrResp(final int index) {
        new NewsCurrReq(type, 20, index).get(new TioCallback<NewsCurrResp>() {
            @Override
            public void onTioSuccess(NewsCurrResp resp) {
                boolean firstPage = resp.isFirstPage();
                boolean lastPage = resp.isLastPage();
                ArrayList<NewsModel> models = new ArrayList<>();
                if (!resp.getAllNewsList().isEmpty()) {
                    for (NewsCurrResp.News item : resp.getAllNewsList()) {
                        models.add(new NewsModel(item));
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
