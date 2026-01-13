package com.tiocloud.chat.feature.signin.mvp;

import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.db.dao.CurrUserTableCrud;
import com.watayouxiang.httpclient.callback.TioCallback;
import com.watayouxiang.httpclient.model.response.BannerCurrResp;
import com.watayouxiang.httpclient.model.response.SigInDateListResp;
import com.watayouxiang.httpclient.model.response.SigInResp;

import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class SignInPresenter extends SignInContract.Presenter {

    private final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public SignInPresenter(SignInContract.View view) {
        super(new SignInModel(), view);
    }

    @Override
    public void init() {
        getView().initUI();
        signInit();
    }


    private List<String> getThisWeekSignInData(List<String> checkDateList) {
        String createTime = CurrUserTableCrud.curr_createTime(); //2025-08-22 17:15:10

        try {
            // 解析注册时间，只取日期部分
            SimpleDateFormat fullFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

            java.util.Date registrationDate = fullFormatter.parse(createTime);
            String registrationDateStr = dateFormatter.format(registrationDate);

            // 计算从注册日期开始的7天周期
            java.util.Calendar startCalendar = java.util.Calendar.getInstance();
            startCalendar.setTime(registrationDate);
            startCalendar.set(java.util.Calendar.HOUR_OF_DAY, 0);
            startCalendar.set(java.util.Calendar.MINUTE, 0);
            startCalendar.set(java.util.Calendar.SECOND, 0);
            startCalendar.set(java.util.Calendar.MILLISECOND, 0);

            // 计算今天是注册后的第几天（从0开始）
            java.util.Calendar today = java.util.Calendar.getInstance();
            today.set(java.util.Calendar.HOUR_OF_DAY, 0);
            today.set(java.util.Calendar.MINUTE, 0);
            today.set(java.util.Calendar.SECOND, 0);
            today.set(java.util.Calendar.MILLISECOND, 0);

            long diffInMillis = today.getTimeInMillis() - startCalendar.getTimeInMillis();
            int daysSinceRegistration = (int) (diffInMillis / (24 * 60 * 60 * 1000));

            // 确定当前周期的起始日期（注册日期后的第 (daysSinceRegistration / 7) * 7 天）
            int currentCycleDay = daysSinceRegistration % 7;
            java.util.Calendar cycleStart = (java.util.Calendar) startCalendar.clone();
            cycleStart.add(java.util.Calendar.DAY_OF_YEAR, (daysSinceRegistration / 7) * 7);

            List<String> thisWeekData = new ArrayList<>();
            java.util.Calendar current = (java.util.Calendar) cycleStart.clone();

            // 生成7天的数据
            for (int i = 0; i < 7; i++) {
                String dateStr = dateFormatter.format(current.getTime());
                if (checkDateList.contains(dateStr)) {
                    thisWeekData.add(dateStr); // 已签到
                } else {
                    thisWeekData.add("null"); // 未签到
                }
                current.add(java.util.Calendar.DAY_OF_YEAR, 1);
            }

            return thisWeekData;

        } catch (Exception e) {
            java.util.Calendar calendar = java.util.Calendar.getInstance();
            calendar.setFirstDayOfWeek(java.util.Calendar.MONDAY);
            calendar.setTimeInMillis(System.currentTimeMillis());

            // 获取本周一
            calendar.set(java.util.Calendar.DAY_OF_WEEK, java.util.Calendar.MONDAY);
            java.util.Calendar weekStart = (java.util.Calendar) calendar.clone();

            List<String> thisWeekData = new ArrayList<>();
            java.util.Calendar current = (java.util.Calendar) weekStart.clone();
            for (int i = 0; i < 7; i++) {
                String dateStr = formatter.format(current.getTime());
                if (checkDateList.contains(dateStr)) {
                    thisWeekData.add(dateStr); // 已签到
                } else {
                    thisWeekData.add("null"); // 未签到
                }
                current.add(java.util.Calendar.DAY_OF_YEAR, 1);
            }
            return thisWeekData;
        }
    }


    private void signInit() {
        getModel().getSiginDateListReq().get(new TioCallback<SigInDateListResp>() {

            @Override
            public void onTioSuccess(SigInDateListResp sigInDateListResp) {
//                getView().upgradeSignInDayCount(sigInDateListResp.consecutiveDays);
                List<String> datas = new ArrayList<>();
                getView().upgradeSignAmount(sigInDateListResp.allAmount);
                if (sigInDateListResp.checkDateList != null && !sigInDateListResp.checkDateList.isEmpty()) {
                    Collections.sort(sigInDateListResp.checkDateList, String::compareTo);
                    List<String> myList = getThisWeekSignInData(sigInDateListResp.checkDateList);
                    for (String data : myList) {
                        datas.add(sigInDateListResp.map.get(data));
                    }
                }
                if (datas.isEmpty()) {
                    for (int i = 0; i < 7; i++) {
                        datas.add(null);
                    }
                }
                getView().updataReward(datas);
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
        getModel().getBannerCurrReq().get(new TioCallback<BannerCurrResp>() {
            @Override
            public void onTioSuccess(BannerCurrResp bannerCurrResp) {
                if (bannerCurrResp.records != null && !bannerCurrResp.records.isEmpty()) {
                    String url = bannerCurrResp.records.get(0).imagePc;
                    getView().upgradeBanner(url);
                } else {
                    getView().upgradeBanner("");
                }
            }

            @Override
            public void onTioError(String msg) {
                getView().upgradeBanner("");
            }
        });
    }

    @Override
    public void sigInCurr() {
        getModel().getSiginReq().get(new TioCallback<SigInResp>() {
            @Override
            public void onTioSuccess(SigInResp sigInResp) {
                if (sigInResp != null && sigInResp.id != 0) {
                    signInit();
                } else {
                    TioToast.showShort("签到失败");
                }
            }

            @Override
            public void onTioError(String msg) {
                TioToast.showShort(msg);
            }
        });
    }
}
