package com.tiocloud.chat.feature.home.chat.mvp;

import android.text.TextUtils;

import androidx.annotation.NonNull;

import com.watayouxiang.androidutils.utils.PinYin;
import com.watayouxiang.db.event.ChatListTableEvent;
import com.watayouxiang.httpclient.model.response.ChatListResp;
import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.widget.TioToast;

import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/**
 * author : TaoWang
 * date : 2020-02-11
 * desc :
 */
public class ChatPresenter extends ChatContract.Presenter {

    private ChatListResp currentLists;

    public ChatPresenter(ChatContract.View view) {
        super(new ChatModel(), view, true);
    }

    @Override
    public void search(String str) {
        //根据str 对currentLists进行搜索
        if (currentLists != null) {
            if (TextUtils.isEmpty(str)) {
                getView().onChatListRespSuccess(currentLists);
            } else {
                ChatListResp data = new ChatListResp();
                List<ChatListResp.List> filteredList = new LinkedList<>();
                String lowerSearchStr = str.toLowerCase();

                for (ChatListResp.List list : currentLists) {
                    // 汉字匹配
                    if (!TextUtils.isEmpty(list.name) && list.name.contains(str)) {
                        filteredList.add(list);
                        continue;
                    }
                    String[] pinyin = PinYin.getPinYins(list.name);
                    // 拼音匹配（不区分大小写）
                    if (pinyin != null && pinyin.length == 2) {
                        if (!TextUtils.isEmpty(pinyin[0]) && pinyin[0].toLowerCase().contains(lowerSearchStr)) {
                            filteredList.add(list);
                            continue;
                        }
                        // 首字母匹配（不区分大小写）
                        if (!TextUtils.isEmpty(pinyin[1]) && pinyin[1].toLowerCase().contains(lowerSearchStr)) {
                            filteredList.add(list);
                        }
                    }
                }

                data.addAll(filteredList);
                getView().onChatListRespSuccess(data);
            }
        }
    }

    @Override
    public void init() {
        getView().initUI();
        queryAllFromDB();
    }

    @Override
    public void getChatList(boolean forceHttpReq) {
        ChatContract.Model model = getModel();
        if (model == null) return;

        model.getChatList(new BaseModel.DataProxy<ChatListResp>() {
            @Override
            public void onSuccess(ChatListResp lists) {
                super.onSuccess(lists);
                ChatContract.View view = getView();
                if (view != null) {
                    currentLists = lists;
                    view.onChatListRespSuccess(currentLists);
                }
            }

            @Override
            public void onFailure(String msg) {
                super.onFailure(msg);
                TioToast.showShort(msg);
            }

            @Override
            public void onFinish() {
                super.onFinish();
                ChatContract.View view = getView();
                if (view != null) {
                    view.onEndRefresh();
                }
            }
        });
    }

    @Override
    public void queryAllFromDB() {
        getModel().queryAllFromDB(new BaseModel.DataProxy<ChatListResp>() {
            @Override
            public void onSuccess(ChatListResp resp) {
                super.onSuccess(resp);
                if (resp != null && !resp.isEmpty()) {
                    // 数据库有数据，显示出来
                    ChatContract.View view = getView();
                    if (view != null) {
                        currentLists = resp;
                        view.onChatListRespSuccess(resp);
                    }
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onChatListTableEvent(@NonNull ChatListTableEvent event) {
        getView().onChatListTableEvent(event);
    }
}
