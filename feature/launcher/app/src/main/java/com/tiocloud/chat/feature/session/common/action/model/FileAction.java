package com.tiocloud.chat.feature.session.common.action.model;

import android.content.Intent;

import com.tiocloud.chat.R;
import com.tiocloud.chat.feature.session.common.action.model.base.BaseUploadAction;
import com.watayouxiang.androidutils.tools.FilePicker;
import com.watayouxiang.imclient.TioIMClient;

/**
 * author : TaoWang
 * date : 2019-12-30
 * desc : 文件操作
 */
public class FileAction extends BaseUploadAction {
    public FileAction() {
        super(R.drawable.ic_file_session, R.string.file);
    }

    @Override
    public void onClick() {
        FilePicker.openSystemFile(fragment);

        // 取消 "App进入后台时，自动断开连接"
        TioIMClient.getInstance().setAutoDisconnectOnAppBackground(false);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == FilePicker.REQUEST_CODE) {

            // 恢复 "App进入后台时，自动断开连接"
            TioIMClient.getInstance().setAutoDisconnectOnAppBackground(true);

            String filPath = FilePicker.onActivityResult(requestCode, resultCode, data);
            if (filPath != null) {
                getUploadPresenter().uploadFile(fragment.getChatLinkId(), filPath);
            }
        }
    }
}
