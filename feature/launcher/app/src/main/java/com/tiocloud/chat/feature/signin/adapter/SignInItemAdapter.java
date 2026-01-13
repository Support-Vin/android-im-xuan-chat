package com.tiocloud.chat.feature.signin.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.tiocloud.chat.R;

import java.util.List;

public class SignInItemAdapter extends RecyclerView.Adapter<SignInItemAdapter.SignInItemViewHolder> {

    private List<SignInItemEntity> signInItemList;
    private final int currentItem;
    private final View.OnClickListener onClickListener;

    public SignInItemAdapter(List<SignInItemEntity> signInItemList, int currentItem, View.OnClickListener onClickListener) {
        this.signInItemList = signInItemList;
        this.currentItem = currentItem;
        this.onClickListener = onClickListener;
    }

    @NonNull
    @Override
    public SignInItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.tio_sign_in_item, parent, false);
        return new SignInItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SignInItemViewHolder holder, int position) {
        SignInItemEntity item = signInItemList.get(position);

        // 设置第几天
        holder.tvSignInDay.setText("第" + item.getDay() + "天");

        // 设置签到状态
        holder.tvSignInText.setText(item.getStatus());

        // 设置钻石数量
        holder.tvSignInAmount.setText(item.getAmount());

        // 根据是否签到控制钻石数量的显示
        if (item.isSigned()) {
            holder.tvSignInAmount.setVisibility(View.VISIBLE);
        } else {
            holder.tvSignInAmount.setVisibility(View.INVISIBLE);
        }
        if (position == currentItem) {
            holder.layout.setBackground(ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.orange_border_background));
            holder.layout.setOnClickListener(onClickListener);
        }
    }

    @Override
    public int getItemCount() {
        return signInItemList != null ? signInItemList.size() : 0;
    }

    static class SignInItemViewHolder extends RecyclerView.ViewHolder {
        LinearLayout layout;
        TextView tvSignInDay;
        TextView tvSignInText;
        TextView tvSignInAmount;

        public SignInItemViewHolder(@NonNull View itemView) {
            super(itemView);
            layout = itemView.findViewById(R.id.ll_sign_in);
            tvSignInDay = itemView.findViewById(R.id.tv_sign_in_day);
            tvSignInText = itemView.findViewById(R.id.tv_sign_in_text);
            tvSignInAmount = itemView.findViewById(R.id.tv_sign_in_amount);
        }
    }

    // 更新数据的方法
    public void updateData(List<SignInItemEntity> newList) {
        this.signInItemList = newList;
        notifyDataSetChanged();
    }
}
