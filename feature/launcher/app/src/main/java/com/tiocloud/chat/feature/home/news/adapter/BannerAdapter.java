package com.tiocloud.chat.feature.home.news.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tiocloud.chat.R;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;
import com.watayouxiang.httpclient.model.response.BannerCurrResp;
import com.watayouxiang.httpclient.model.response.NewsCurrResp;

import java.util.List;

public class BannerAdapter extends com.youth.banner.adapter.BannerAdapter<BannerCurrResp.BannerNews, BannerAdapter.BannerViewHolder> {

    public BannerAdapter(List<BannerCurrResp.BannerNews> mDatas) {
        super(mDatas);
    }

    //添加item点击时间监听
    private OnItemClickListener mOnItemClickListener;

    public interface OnItemClickListener {
        void onItemClick(BannerCurrResp.BannerNews bannerNews);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.mOnItemClickListener = listener;
    }

    @Override
    public BannerViewHolder onCreateHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tio_banner_item, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindView(BannerViewHolder holder, BannerCurrResp.BannerNews data, int position, int size) {
        holder.imageView.loadUrl(data.imageUrl);
        Log.e("BannerAdapter", "onBindView: " + data.imageUrl);
    }


    static class BannerViewHolder extends RecyclerView.ViewHolder {
        TioImageView imageView;

        public BannerViewHolder(@NonNull View view) {
            super(view);
            imageView = view.findViewById(R.id.iv_banner);
        }
    }
}
