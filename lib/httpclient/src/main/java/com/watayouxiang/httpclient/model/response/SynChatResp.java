package com.watayouxiang.httpclient.model.response;

import com.watayouxiang.httpclient.model.response.internal.ChatListBean;
import com.watayouxiang.httpclient.model.response.internal.SynItemBean;

import java.util.List;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/08/28
 *     desc   :
 * </pre>
 */
public class SynChatResp {


    /**
     * 是否是全部拉取
     * 1 是，2 否
     */
    private int all;
    /**
     * 同步对象
     */
    private SynItemBean synitem;
    /**
     * 同步的更新/插入的会话列表：注意有可能是viewflag=2的会话
     */
    private List<ChatListBean> chatlist;
    /**
     * 删除的会话列表
     */
    private List<ChatListBean> dellist;

    public int getAll() {
        return all;
    }

    public void setAll(int all) {
        this.all = all;
    }

    public SynItemBean getSynitem() {
        return synitem;
    }

    public void setSynitem(SynItemBean synitem) {
        this.synitem = synitem;
    }

    public List<ChatListBean> getChatlist() {
        return chatlist;
    }

    public void setChatlist(List<ChatListBean> chatlist) {
        this.chatlist = chatlist;
    }

    public List<ChatListBean> getDellist() {
        return dellist;
    }

    public void setDellist(List<ChatListBean> dellist) {
        this.dellist = dellist;
    }
}
