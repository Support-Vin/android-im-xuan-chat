package com.watayouxiang.httpclient.callback;

import androidx.annotation.NonNull;

import com.lzy.okgo.callback.AbsCallback;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;

import java.io.File;

public abstract class TioFileCallback extends AbsCallback<File> {

    private final TioFileConvert convert;    //文件转换类

    public TioFileCallback() {
        this(null);
    }

    public TioFileCallback(String destFileName) {
        this(null, destFileName);
    }

    public TioFileCallback(String destFileDir, String destFileName) {
        convert = new TioFileConvert(destFileDir, destFileName);
        convert.setCallback(this);
    }

    @Override
    public File convertResponse(okhttp3.Response response) throws Throwable {
        File file = convert.convertResponse(response);
        response.close();
        return file;
    }

    // ====================================================================================
    // 原生
    // ====================================================================================

    @Override
    public void onStart(Request<File, ? extends Request> request) {
        super.onStart(request);
    }

    @Override
    public void onSuccess(Response<File> response) {
        onResponse(response);
    }

    @Override
    public void onError(Response<File> response) {
        super.onError(response);
        onResponse(response);
    }

    @Override
    public void onFinish() {
        super.onFinish();
    }

    @Override
    public void downloadProgress(Progress progress) {
        super.downloadProgress(progress);
    }

    // ====================================================================================
    // t-io
    // ====================================================================================

    private void onResponse(Response<File> response) {
        if (response.isSuccessful()) {
            File body = response.body();
            if (body != null) {
                onTioSuccess(body);
            } else {
                onTioError();
            }
        } else {
            onTioError();
        }
    }

    public void onTioSuccess(@NonNull File file) {
    }

    public void onTioError() {
    }
}
