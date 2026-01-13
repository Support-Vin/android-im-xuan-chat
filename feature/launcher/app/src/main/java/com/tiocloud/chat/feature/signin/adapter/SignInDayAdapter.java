package com.tiocloud.chat.feature.signin.adapter;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.tiocloud.chat.R;

import java.util.List;
import java.util.Map;

public class SignInDayAdapter extends RecyclerView.Adapter<SignInDayAdapter.ViewHolder> {

    private final List<TimeUtil.DayWeek> list;
    private final Map<String, String> map;
    private int index;

    public SignInDayAdapter(List<String> siginlist, Map<String, String> map) {
        this.map = map;
        this.list = TimeUtil.getMonthInfoList();
        TimeUtil.DayWeek week = TimeUtil.getCurrentDate();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).dayOfMonth.equals(week.dayOfMonth)) {
                this.index = i;
            }
        }
        for (String s : siginlist) {
            for (TimeUtil.DayWeek dayWeek : list) {
                if (s.contains(dayWeek.dayOfMonth)) {
                    dayWeek.isSignIn = true;
                }
            }
        }
        TimeUtil.getMonthInfoList();
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.tio_sign_in_day_item, parent, false);
        return new ViewHolder(view);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TimeUtil.DayWeek dayWeek = list.get(position);
        if (dayWeek.isSignIn) {
            setSignIn(holder, dayWeek.dayOfWeek, dayWeek.dayNum, map.get(dayWeek.dayOfMonth), index == position);
        } else {
            setDayNum(holder, dayWeek.dayNum);
        }


//        holder.tv_day.setText(dayWeek.dayOfWeek);
//        if (index == position) {
//            holder.ll_item.setBackgroundColor(Color.parseColor("#D7000F"));
//            holder.tv_day.setTextColor(Color.WHITE);
//            holder.tv_sign_in.setTextColor(Color.WHITE);
//            holder.v_dot.setBackgroundColor(Color.WHITE);
//        } else {
//            holder.ll_item.setBackgroundColor(Color.WHITE);
//            holder.tv_day.setTextColor(Color.parseColor("#AFB2B7"));
//            holder.tv_sign_in.setTextColor(Color.parseColor("#2A2424"));
//            holder.v_dot.setBackgroundColor(Color.parseColor("#D7000F"));
//        }
//        if (dayWeek.isSignIn) {
//            holder.tv_sign_in.setVisibility(View.VISIBLE);
//            holder.v_dot.setVisibility(View.VISIBLE);
//        } else {
//            holder.tv_sign_in.setVisibility(View.GONE);
//            holder.v_dot.setVisibility(View.GONE);
//        }
    }


    @SuppressLint("SetTextI18n")
    private void setSignIn(@NonNull ViewHolder holder, String day, String num, String amount, boolean isCurrent) {
        holder.llDay.setVisibility(View.GONE);
        holder.ll_item.setVisibility(View.VISIBLE);
        holder.tvAmount.setText("+" + amount);
        holder.tvDayNum.setText(num);
        holder.tvSignDayNum.setText(num);
        holder.tv_day.setText(day);
        if (isCurrent) {
            holder.ll_item.setBackgroundColor(Color.parseColor("#D7000F"));
            holder.tvSignDayNum.setTextColor(Color.WHITE);
            holder.tvDayNum.setTextColor(Color.WHITE);
            holder.tvAmount.setTextColor(Color.WHITE);
            holder.tv_day.setTextColor(Color.WHITE);
            holder.tv_sign_in.setTextColor(Color.WHITE);
            holder.v_dot.setBackgroundColor(Color.WHITE);
        } else {
            holder.ll_item.setBackgroundColor(Color.WHITE);
            holder.tvSignDayNum.setTextColor(Color.parseColor("#302222"));
            holder.tvDayNum.setTextColor(Color.parseColor("#302222"));
            holder.tv_day.setTextColor(Color.parseColor("#AFB2B7"));
            holder.tv_sign_in.setTextColor(Color.parseColor("#2A2424"));
            holder.tvAmount.setTextColor(Color.parseColor("#D7000F"));
            holder.v_dot.setBackgroundColor(Color.parseColor("#D7000F"));
        }
    }

    private void setDayNum(@NonNull ViewHolder holder, String num) {
        holder.ll_item.setVisibility(View.GONE);
        holder.llDay.setVisibility(View.VISIBLE);
        holder.tvDayNum.setText(num);
    }

    @Override
    public int getItemCount() {
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public int getIndex() {
        return index;
    }


    public class ViewHolder extends RecyclerView.ViewHolder {

        private LinearLayout ll_item;
        private TextView tv_day;
        private TextView tv_sign_in;
        private TextView tvAmount;
        private TextView tvSignDayNum;
        private View v_dot;
        private LinearLayout llDay;
        private TextView tvDayNum;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ll_item = itemView.findViewById(R.id.ll_item);
            tv_day = itemView.findViewById(R.id.tv_day);
            tv_sign_in = itemView.findViewById(R.id.tv_sign_in);
            v_dot = itemView.findViewById(R.id.v_dot);
            llDay = itemView.findViewById(R.id.ll_day);
            tvDayNum = itemView.findViewById(R.id.tv_day_num);
            tvAmount = itemView.findViewById(R.id.tv_amount);
            tvSignDayNum = itemView.findViewById(R.id.tv_sign_day_num);
        }
    }


    public enum SignInState {
        SIGN_IN,
        UN_SIGN_IN,
    }
}
