package com.tiocloud.chat.mvp.launcher;

import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.tiocloud.chat.util.AppUpdateTool;
import com.tiocloud.chat.widget.dialog.tio.ProtectGuideDialog;
import com.watayouxiang.androidutils.mvp.BaseModel;
import com.watayouxiang.androidutils.widget.TioToast;

/**
 * author : TaoWang
 * date : 2020-02-12
 * desc : 应用启动表现层
 */
public class LauncherPresenter extends LauncherContract.Presenter {

    private AppUpdateTool appUpdateTool;

    public LauncherPresenter(LauncherContract.View view) {
        super(view);
    }

    @Override
    public void detachView() {
        super.detachView();
        if (appUpdateTool != null) {
            appUpdateTool.release();
        }
    }

    @Override
    public void init() {
        checkAppUpdate();
    }

    private void checkAppUpdate() {
        // 检测app更新
        if (appUpdateTool == null) {
            appUpdateTool = new AppUpdateTool(getView().getActivity());
            appUpdateTool.setOnNextStepListener(this::showGuideDialog);
        }
        appUpdateTool.checkUpdateOnLauncher();
    }

    private void showGuideDialog() {
        // 显示隐私政策确认弹窗
        new ProtectGuideDialog(getView().getActivity(), this::reqPermission).checkConfirm();
    }

    private void reqPermission() {
        // 请求权限
        PermissionUtils.permission(PermissionConstants.PHONE)
                .rationale((activity, shouldRequest) -> shouldRequest.again(true))
                .callback((isAllGranted, granted, deniedForever, denied) -> reqConfig())
                .request();
    }

    private void reqConfig() {
        // 获取配置信息
        getModel().requestConfig(new BaseModel.DataProxy<Void>() {
            @Override
            public void onSuccess(Void aVoid) {
                openNextPage();
            }

            @Override
            public void onFailure(String msg) {
                super.onFailure(msg);
                exitApp("获取配置信息失败：" + msg);
            }
        });
    }

    private void openNextPage() {
        if (!getModel().isLogin()) {
            getView().openLoginPage();
        } else {
            getView().openMainPage();
        }
        getView().finish();
    }

    private void exitApp(String reason) {
        TioToast.showShort(reason);
        AppUtils.exitApp();
    }
}
