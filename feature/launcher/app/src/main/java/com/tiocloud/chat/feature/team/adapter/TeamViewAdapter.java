package com.tiocloud.chat.feature.team.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tiocloud.chat.R;
import com.watayouxiang.androidutils.widget.imageview.TioImageView;
import com.watayouxiang.httpclient.model.response.MyTeamListResp;
import com.watayouxiang.httpclient.model.response.MyTeamResp;

import java.util.List;

public class TeamViewAdapter extends RecyclerView.Adapter<TeamViewAdapter.TeamViewHolder> {

    List<MyTeamListResp.MyTeamUser> mData;

    public TeamViewAdapter(List<MyTeamListResp.MyTeamUser> data) {
        mData = data;
    }


    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tio_my_team_item, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        MyTeamListResp.MyTeamUser teamUser = mData.get(position);
        holder.imagerUrl.loadUrl(teamUser.userImage);
        holder.title.setText(teamUser.title);
        holder.liveTime.setText(teamUser.liveTime + "分钟");
        holder.createTime.setText(teamUser.createTime);
    }

    @Override
    public int getItemCount() {
        if (mData != null) {
            return mData.size();
        }
        return 0;
    }

    public static class TeamViewHolder extends RecyclerView.ViewHolder {

        private TioImageView imagerUrl;
        private TextView title;
        private TextView liveTime;
        private TextView createTime;

        public TeamViewHolder(@NonNull View itemView) {
            super(itemView);
            imagerUrl = itemView.findViewById(R.id.iv_user_image);
            title = itemView.findViewById(R.id.tv_title);
            liveTime = itemView.findViewById(R.id.tv_live_time);
            createTime = itemView.findViewById(R.id.tv_create_time);
        }
    }
}
