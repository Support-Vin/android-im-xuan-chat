package com.watayouxiang.httpclient.model.response;

import android.annotation.SuppressLint;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * author : TaoWang
 * date : 2020-01-07
 * desc :
 */
public class MyTeamListResp implements Serializable {

    @SuppressLint("SimpleDateFormat")
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public List<MyTeamUser> getAllUser() {
        ArrayList<MyTeamUser> list = new ArrayList<>();

        for (TeamUser teamUser : records) {
            Date date = new Date(Long.parseLong(teamUser.createtime));
            MyTeamUser user = new MyTeamUser();
            user.title = teamUser.nick;
            user.createTime = sdf.format(date);
            user.liveTime = teamUser.liveDuration + "";
            user.userImage = teamUser.avatar;
            list.add(user);
        }
        return list;
    }

    public static class MyTeamUser implements Serializable {
        public String userImage;
        public String title;

        public String liveTime;
        public String createTime;
    }


    /**
     * total : 0
     * current : 1
     * pages : 0
     * size : 1000
     * records : []
     */

    public int total;
    public int current;
    public int pages;
    public int size;
    public List<TeamUser> records;

    public static class TeamUser implements Serializable {


        public int id;//		intege
        public String avatar;//头像
        public String nick;//昵称
        public String createtime;//	创建时间	string
        public int liveDuration;//	直播时长	integer

        public String loginname;//	登录名称	string
        public String superiorName;//	上级名称	string
        public String invitecode;//	邀请码	string
        public int grade;//	分销等级	integer


    }

}
