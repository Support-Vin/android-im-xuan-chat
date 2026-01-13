package com.tiocloud.chat.feature.signin.adapter;

import android.os.Build;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TimeUtil {

    private static final String FORMATTER = "yyyy-MM-dd";
    private static final String[] CHINESE_NUMBERS = {
            "", "一", "二", "三", "四", "五", "六", "七", "八", "九", "十",
            "十一", "十二", "十三", "十四", "十五", "十六", "十七", "十八", "十九", "二十",
            "二十一", "二十二", "二十三", "二十四", "二十五", "二十六", "二十七", "二十八", "二十九", "三十", "三十一"
    };

    public static DayWeek getCurrentDate() {
        DayWeek dayWeek = new DayWeek();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LocalDate today = LocalDate.now();
            String dayOfWeek = today.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.CHINA);
            String dayOfMonth = today.format(DateTimeFormatter.ofPattern(FORMATTER));
            dayWeek.dayOfWeek = dayOfWeek;
            dayWeek.dayNum = String.valueOf(today.getDayOfMonth());
            dayWeek.dayOfMonth = dayOfMonth;
        }
        return dayWeek;
    }

    public static List<DayWeek> getMonthInfoList() {
        List<DayWeek> monthInfoList = new ArrayList<>();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LocalDate today = LocalDate.now();
            int currentYear = today.getYear();
            int currentMonth = today.getMonthValue();
            LocalDate firstDayOfMonth = null;

            firstDayOfMonth = LocalDate.of(currentYear, currentMonth, 1);
            LocalDate lastDayOfMonth = firstDayOfMonth.withDayOfMonth(firstDayOfMonth.lengthOfMonth());

            for (LocalDate date = firstDayOfMonth; !date.isAfter(lastDayOfMonth); date = date.plusDays(1)) {
                String dayOfMonth = date.format(DateTimeFormatter.ofPattern(FORMATTER));
                DayWeek dayWeek = new DayWeek();
                dayWeek.dayOfWeek = "第" + date.getDayOfMonth() + "天";
                dayWeek.dayNum = String.valueOf(date.getDayOfMonth());
                dayWeek.dayOfMonth = dayOfMonth;
                monthInfoList.add(dayWeek);
            }
        }

        return monthInfoList;
    }


    public static String getCurrentYearMonth() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LocalDate today = LocalDate.now();
            return today.format(DateTimeFormatter.ofPattern("yyyy.MM"));
        }
        return ""; // 如果不支持，返回空字符串或其他默认值
    }


    private static String getChineseNumber(int number) {
        if (number < 1 || number > 31) {
            return String.valueOf(number); // 如果超出范围，返回数字本身
        }
        return CHINESE_NUMBERS[number];
    }


    public static class DayWeek {
        public String dayOfWeek;
        public String dayOfMonth;
        public String dayNum;
        public boolean isSignIn = false;
    }

}
