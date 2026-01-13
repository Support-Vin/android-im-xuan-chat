package com.watayouxiang.imclient.event;

import androidx.annotation.NonNull;

/**
 * author : TaoWang
 * date : 2020/3/24
 * desc : 长连接状态
 */
public class TioNumEvent {

    public final int index;

    public final int num;

    public TioNumEvent(int index, int num) {
        this.index = index;
        this.num = num;
    }
}
