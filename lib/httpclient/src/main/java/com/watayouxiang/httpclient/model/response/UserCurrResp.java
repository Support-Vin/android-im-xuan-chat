package com.watayouxiang.httpclient.model.response;

import java.io.Serializable;
import java.util.List;

/**
 * author : TaoWang
 * date : 2020-01-07
 * desc :
 */
public class UserCurrResp implements Serializable {

    public String avatar;
    public String avatarbig;
    public String createtime;
    public String domain;
    public int id;
    public boolean invFlag;
    public String invitecode;
    public IpInfoBean ipInfo;
    public int ipid;
    public int level;
    public boolean mg;
    public String nick;
    public String reghref;
    public int registertype;
    public String remark;
    public int status;
    public int thirdstatus;
    public String updatetime;
    public int xx;
    public List<String> roles;
    /**
     * 消息提醒开关：1：开启；2：不开启
     */
    public int msgremindflag;
    /**
     * 直播开关：1：开启；2：不开启
     */
    public int openflag;
    /**
     * 手机号
     */
    public String loginname;
    /**
     * 手机绑定状态：1 绑定，2 未绑定
     */
    public int phonebindflag;
    /**
     * 三方绑定状态：1 绑定，2 未绑定
     */
    public int thirdbindflag;
    /**
     * 邮箱
     */
    public String email;
    /**
     * 性别：1：男；2：女；3:保密
     */
    public int sex;
    /**
     * 签名
     */
    public String sign;
    /**
     * 好友验证-开关：1：开启验证；2：不开启
     */
    public int fdvalidtype;
    /**
     * 允许他人搜索-开关：1：开启允许搜索；2：不开启
     */
    public int searchflag;

    public String getSex() {
        switch (sex) {
            case 1:
                return "男";
            case 2:
                return "女";
            case 3:
                return "保密";
            default:
                return "";
        }
    }


    public boolean isBindPhone() {
        return phonebindflag == 1;
    }

    public boolean isThirdbindflag() {
        return thirdbindflag == 1;
    }

    public String getRegion() {
        if (ipInfo == null) return "";
        String country = ipInfo.country;
        String province = ipInfo.province;
        String city = ipInfo.city;
        return country + " " + province + " " + city;
    }

    public static class IpInfoBean implements Serializable {
        /**
         * area :
         * city : 杭州市
         * country : 中国
         * operator : 联通
         * province : 浙江省
         */

        public String area;
        public String city;
        public String country;
        public String operator;
        public String province;
    }

    @Override
    public String toString() {
        return "UserCurrResp{" +
                ", nick='" + nick + '\'' +
                ", remark='" + remark + '\'' +
                ", id=" + id +
                ", roles=" + roles +
                '}';
    }
}
