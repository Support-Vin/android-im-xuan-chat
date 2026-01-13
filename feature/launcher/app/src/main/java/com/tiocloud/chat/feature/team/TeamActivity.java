package com.tiocloud.chat.feature.team;

import com.blankj.utilcode.util.BarUtils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.tiocloud.chat.R;
import com.tiocloud.chat.databinding.TioMyTeamActivityBinding;
import com.tiocloud.chat.feature.team.adapter.TeamViewAdapter;
import com.tiocloud.chat.feature.team.mvp.TeamContract;
import com.tiocloud.chat.feature.team.mvp.TeamPresenter;
import com.tiocloud.chat.util.StringUtil;
import com.watayouxiang.androidutils.page.TioActivity;
import com.watayouxiang.httpclient.model.response.MyTeamListResp;
import com.watayouxiang.httpclient.model.response.UserCurrResp;

import java.util.List;

/**
 * author : TaoWang
 * date : 2020-02-19
 * desc :
 */
public class TeamActivity extends TioActivity implements TeamContract.View {


    private TioMyTeamActivityBinding binding;

    public static void start(Context context) {
        Intent starter = new Intent(context, TeamActivity.class);
        context.startActivity(starter);
    }

    private final TeamPresenter presenter = new TeamPresenter(this);


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.tio_my_team_activity);
        presenter.init();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        presenter.detachView();
    }

    @Override
    public void upgradeIncome(double myTeamResp) {
        binding.tvPhone.setText(String.valueOf(myTeamResp));
    }

    @Override
    public void upgradeUserInfo(UserCurrResp resp) {
        binding.tvName.setText(StringUtil.nonNull(resp.nick));
        binding.hivAvatar.load_tioAvatar(resp.avatar);
    }

    @Override
    public void upgradeTeamUsers(List<MyTeamListResp.MyTeamUser> list) {
        binding.rvLevel.setAdapter(new TeamViewAdapter(list));
    }

    @Override
    public void selectLevelViewChange(int level) {
        binding.tvLevelOne.setTextColor(Color.parseColor("#AFB2B7"));
        binding.tvLevelTwo.setTextColor(Color.parseColor("#AFB2B7"));
        binding.tvLevelThree.setTextColor(Color.parseColor("#AFB2B7"));
        binding.tvLevelOne.setBackgroundColor(Color.parseColor("#F2F2F2"));
        binding.tvLevelTwo.setBackgroundColor(Color.parseColor("#F2F2F2"));
        binding.tvLevelThree.setBackgroundColor(Color.parseColor("#F2F2F2"));
        switch (level) {
            case 0:
                binding.tvLevelOne.setBackgroundColor(Color.parseColor("#D7000F"));
                binding.tvLevelOne.setTextColor(Color.parseColor("#FFFFFF"));
                break;
            case 1:
                binding.tvLevelTwo.setBackgroundColor(Color.parseColor("#D7000F"));
                binding.tvLevelTwo.setTextColor(Color.parseColor("#FFFFFF"));
                break;
            case 2:
                binding.tvLevelThree.setBackgroundColor(Color.parseColor("#D7000F"));
                binding.tvLevelThree.setTextColor(Color.parseColor("#FFFFFF"));
                break;
            default:
                throw new IllegalStateException("not level=" + level);
        }
    }

    @Override
    public void initUI() {
        BarUtils.setStatusBarLightMode(this, false);
        BarUtils.setStatusBarCustom(binding.flStatusBar);
        binding.ivBack.setOnClickListener(v -> finish());
        binding.tvLevelOne.setOnClickListener(v -> presenter.selectLevelViewChange(0));
        binding.tvLevelTwo.setOnClickListener(v -> presenter.selectLevelViewChange(1));
        binding.tvLevelThree.setOnClickListener(v -> presenter.selectLevelViewChange(2));
        binding.rvLevel.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
//        binding.rvLevel.addItemDecoration(new SpacesItemDecoration(10));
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

}
