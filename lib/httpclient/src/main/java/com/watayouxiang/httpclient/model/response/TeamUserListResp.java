package com.watayouxiang.httpclient.model.response;

import androidx.annotation.NonNull;

import java.io.Serializable;
import java.util.List;

/**
 * author : TaoWang
 * date : 2020-01-07
 * desc :
 */
public class TeamUserListResp implements Serializable {

    public List<TeamUser> teamUsers;

    public static class TeamUser implements Serializable {

        public String userImage;

        public String title;

        public String liveTime;

        public String createTime;

        @NonNull
        @Override
        public String toString() {
            return "TeamUser{" +
                    "userImage='" + userImage + '\'' +
                    ", title=" + title +
                    ", liveTime=" + liveTime +
                    ", createTime=" + createTime +
                    '}';
        }
    }

}
