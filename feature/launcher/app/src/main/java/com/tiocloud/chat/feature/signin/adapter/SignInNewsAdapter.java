package com.tiocloud.chat.feature.signin.adapter;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tiocloud.chat.R;

import java.util.List;

public class SignInNewsAdapter extends RecyclerView.Adapter<SignInNewsAdapter.ViewHolder> {

    private final List<SignInNewsModel> list;

    public SignInNewsAdapter(List<SignInNewsModel> list) {
        this.list = list;
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tio_sign_in_news_item, parent, false);
        return new ViewHolder(view);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SignInNewsModel data = list.get(position);
        holder.tv_day.setText(String.valueOf(data.day));
        holder.tv_week.setText(getDay(data.week));
        holder.rvNews.setAdapter(new NewsAdapter(data.list));
    }

    //将数字0-7转换为一到七
    private String getDay(int day) {
        switch (day) {
            case 1:
                return "星期二";
            case 2:
                return "星期三";
            case 3:
                return "星期四";
            case 4:
                return "星期五";
            case 5:
                return "星期六";
            case 6:
                return "星期日";
            default:
                return "星期一";
        }
    }

    @Override
    public int getItemCount() {
        if (list != null) {
            return list.size();
        }
        return 0;
    }


    public class ViewHolder extends RecyclerView.ViewHolder {

        private TextView tv_day;
        private TextView tv_week;
        private RecyclerView rvNews;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tv_day = itemView.findViewById(R.id.tv_day);
            tv_week = itemView.findViewById(R.id.tv_week);
            rvNews = itemView.findViewById(R.id.rv_news);
            rvNews.setLayoutManager(new LinearLayoutManager(itemView.getContext(),
                    LinearLayoutManager.VERTICAL, false));
            rvNews.addItemDecoration(new SpacesItemDecoration(20));
        }
    }


    private static class SpacesItemDecoration extends RecyclerView.ItemDecoration {
        private final int verticalSpace;

        public SpacesItemDecoration(int verticalSpace) {
            this.verticalSpace = verticalSpace;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            outRect.bottom = verticalSpace;
        }
    }


    public static class SignInNewsModel {
        public int day;
        public int week;
        public List<News> list;

        public static class News {
            public String title;
            public String content;
        }

    }


    public static class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.ViewHolder> {

        private final List<SignInNewsModel.News> list;

        public NewsAdapter(List<SignInNewsModel.News> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tio_sign_in_news_item2, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            SignInNewsModel.News news = list.get(position);
            holder.tv_title.setText(news.title);
            holder.tv_content.setText(news.content);
        }

        @Override
        public int getItemCount() {
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {
            private TextView tv_title;
            private TextView tv_content;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                tv_title = itemView.findViewById(R.id.tv_title);
                tv_content = itemView.findViewById(R.id.tv_content);
            }
        }
    }
}
