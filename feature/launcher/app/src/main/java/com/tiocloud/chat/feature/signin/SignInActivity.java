package com.tiocloud.chat.feature.signin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.blankj.utilcode.util.BarUtils;
import com.tiocloud.chat.R;
import com.tiocloud.chat.databinding.TioSignInActivityBinding;
import com.tiocloud.chat.feature.signin.adapter.SignInItemAdapter;
import com.tiocloud.chat.feature.signin.adapter.SignInItemEntity;
import com.tiocloud.chat.feature.signin.mvp.SignInContract;
import com.tiocloud.chat.feature.signin.mvp.SignInPresenter;
import com.tiocloud.newpay.feature.withdraw.mvp.ServiceWithdrawModel;
import com.watayouxiang.androidutils.page.TioActivity;
import com.watayouxiang.db.dao.CurrUserTableCrud;
import com.watayouxiang.imclient.TioIMClient;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * author : TaoWang
 * date : 2020-02-19
 * desc :
 */
public class SignInActivity extends TioActivity implements SignInContract.View {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());

    private TioSignInActivityBinding binding;

    public static void start(Context context) {
        Intent starter = new Intent(context, SignInActivity.class);
        context.startActivity(starter);
    }

    private final SignInPresenter presenter = new SignInPresenter(this);


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.tio_sign_in_activity);
        presenter.init();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        presenter.detachView();
    }


    @Override
    public void initUI() {
        BarUtils.setStatusBarLightMode(this, false);
        BarUtils.setStatusBarCustom(binding.flStatusBar);
        binding.ivBack.setOnClickListener(v -> finish());
        binding.btnSign.setOnClickListener(v -> TioIMClient.getInstance().getEventEngine().post(new ServiceWithdrawModel()));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        binding.gv.setLayoutManager(gridLayoutManager);
    }

    private static int getCurrentDayOfWeekWithJava8() {
        String time = CurrUserTableCrud.curr_createTime();//2025-08-22 17:15:10
        try {
            assert time != null;
            Date registrationDate = sdf.parse(time);
            Date currentDate = new Date();
            assert registrationDate != null;

            // 使用SimpleDateFormat只提取日期部分
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            String registrationDateString = dateFormat.format(registrationDate);
            String currentDateString = dateFormat.format(currentDate);

            Date registrationDateOnly = dateFormat.parse(registrationDateString);
            Date currentDateOnly = dateFormat.parse(currentDateString);

            // 计算相差天数
            assert currentDateOnly != null;
            assert registrationDateOnly != null;
            long diffInMillis = currentDateOnly.getTime() - registrationDateOnly.getTime();
            long daysPassed = diffInMillis / (24 * 60 * 60 * 1000);

            return Math.toIntExact(daysPassed % 7);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void upgradeSignInDayCount(int allCount) {

    }

    @SuppressLint("DefaultLocale")
    @Override
    public void upgradeSignAmount(double amount) {
        binding.tvSigninMoney.setText(String.format("%.2f", amount));
    }

    @Override
    public void updataReward(List<String> listD) {
        List<SignInItemEntity> list = new ArrayList<>();
        for (int i = 0; i < listD.size(); i++) {
            String str = listD.get(i);
            if (str != null) {
                list.add(new SignInItemEntity(i + 1, "已签到", str, true));
            } else {
                list.add(new SignInItemEntity(i + 1, "未签到", null, false));
            }
        }
        SignInItemAdapter adapter = new SignInItemAdapter(list, getCurrentDayOfWeekWithJava8(), view -> presenter.sigInCurr());
        binding.gv.setAdapter(adapter);
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    @Override
    public void upgradeBanner(String url) {
        if (!TextUtils.isEmpty(url)) {
            binding.tioIv.loadUrl(url);
        } else {
            binding.tioIv.setPlaceholderDrawable(getDrawable(R.drawable.signin_tow_bg));
        }
    }


    private static class SpacesItemDecoration extends RecyclerView.ItemDecoration {
        private final int space;

        public SpacesItemDecoration(int verticalSpace) {
            this.space = verticalSpace;
        }

        @Override
        public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            // 获取 GridLayoutManager 的列数
            int spanCount = ((GridLayoutManager) Objects.requireNonNull(parent.getLayoutManager())).getSpanCount();
            // 获取当前 item 的位置
            int position = parent.getChildAdapterPosition(view);

            // 计算当前 item 所在的列
            int column = position % spanCount;

            // 左右间距：左边距为 space，右边距根据是否是最后一列决定
            outRect.left = space - (space / 2); // 左边留出一半间距
            outRect.right = (column == spanCount - 1) ? space - (space / 2) : space / 2; // 右边距

            // 行间距：顶部始终为 space
            outRect.top = space;

//            // 如果是第一行，则不设置顶部间距
//            if (position < spanCount) {
//                outRect.top = 0;
//            }

            // 如果是最后一行，添加底部边距
            int totalItemCount = parent.getAdapter() != null ? parent.getAdapter().getItemCount() : 0;
            if (position >= totalItemCount - spanCount) {
                outRect.bottom = space; // 最后一行设置底部边距
            } else {
                outRect.bottom = 0;
            }
        }
    }

}
