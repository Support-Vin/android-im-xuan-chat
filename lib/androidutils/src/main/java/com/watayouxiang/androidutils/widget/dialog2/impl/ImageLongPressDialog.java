package com.watayouxiang.androidutils.widget.dialog2.impl;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;

import androidx.annotation.NonNull;

import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.PermissionUtils;
import com.lzy.okgo.request.base.Request;
import com.watayouxiang.androidutils.R;
import com.watayouxiang.androidutils.databinding.TioImageLongPressDialogBinding;
import com.watayouxiang.androidutils.listener.OnSingleClickListener;
import com.watayouxiang.androidutils.utils.ImageUtils;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.androidutils.widget.dialog.progress.SingletonProgressDialog;
import com.watayouxiang.androidutils.widget.dialog2.BaseBindingDialog;
import com.watayouxiang.httpclient.TioHttpClient;
import com.watayouxiang.httpclient.callback.TioFileCallback;

import java.io.File;

/**
 * 将远程视频或者图片下载到本地，并同步到系统相册中
 */
public class ImageLongPressDialog extends BaseBindingDialog<TioImageLongPressDialogBinding> {

    private final String url;
    private final Activity context;

    public ImageLongPressDialog(@NonNull Activity context, String url) {
        super(context);
        this.url = url;
        this.context = context;
    }

    @Override
    public int getLayoutId() {
        return R.layout.tio_image_long_press_dialog;
    }

    @NonNull
    @Override
    public Builder getBuilder() {
        return super.getBuilder()
                .setGravity(Gravity.BOTTOM)
                .setWidth(WindowManager.LayoutParams.MATCH_PARENT)
                .setAnimationsResId(R.style.tio_bottom_dialog_anim)
                .setCancelable(true)
                .setCanceledOnTouchOutside(true)
                ;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding.tvCancel.setOnClickListener(view -> dismiss());
        binding.tvSave.setOnClickListener(new OnSingleClickListener() {
            @Override
            public void onSingleClick(View view) {
                reqStorage();
            }
        });
    }

    private void reqStorage() {
        PermissionUtils.permission(PermissionConstants.STORAGE)
                .rationale((activity, shouldRequest) -> shouldRequest.again(true))
                .callback((isAllGranted, granted, deniedForever, denied) -> downloadImage())
                .request();
    }

    private void downloadImage() {
        TioHttpClient.download(url, new TioFileCallback() {
            @Override
            public void onStart(Request<File, ? extends Request> request) {
                super.onStart(request);
                SingletonProgressDialog.show_unCancel(context, "下载中...");
            }

            @Override
            public void onTioSuccess(@NonNull File file) {
                super.onTioSuccess(file);
                try {
                    ImageUtils.sync2SystemAlbum(context, file);
                    file.delete();
                    TioToast.showShort("保存成功");
                } catch (Exception e) {
                    TioToast.showShort("保存失败");
                }
                SingletonProgressDialog.dismiss();
                ImageLongPressDialog.this.dismiss();
            }

            @Override
            public void onTioError() {
                super.onTioError();
                TioToast.showShort("下载失败");
                SingletonProgressDialog.dismiss();
            }
        });
    }

}
