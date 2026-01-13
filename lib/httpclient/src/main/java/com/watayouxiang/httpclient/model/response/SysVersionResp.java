package com.watayouxiang.httpclient.model.response;

import java.io.Serializable;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/09/18
 *     desc   :
 * </pre>
 */
public class SysVersionResp implements Serializable {
    /**
     * 是否有新版本：1：是；2：否
     */
    public int updateflag;
    /**
     * 强制更新标识：1：是；0：否
     */
    public int isForce;
    /**
     * 返回版本号
     */
    public String versionCode;
    /**
     * 文件路径
     */
    public String fileUrl;
    public String linkUrl;
    /**
     * 更新内容
     */
    public String content;

    public int getUpdateflag() {
        return updateflag;
    }

}
