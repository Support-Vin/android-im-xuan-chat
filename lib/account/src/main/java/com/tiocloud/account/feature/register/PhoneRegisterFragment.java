package com.tiocloud.account.feature.register;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.databinding.ObservableField;
import androidx.fragment.app.FragmentActivity;

import com.tiocloud.account.R;
import com.tiocloud.account.databinding.AccountPhoneRegisterFragmentBinding;
import com.tiocloud.account.feature.login.LoginActivity;
import com.tiocloud.account.feature.login_sms.SmsLoginActivity;
import com.tiocloud.account.mvp.register.RegisterContract;
import com.tiocloud.account.mvp.register.RegisterPresenter;
import com.tiocloud.common.ModuleConfig;
import com.watayouxiang.androidutils.page.BindingFragment;
import com.watayouxiang.androidutils.utils.ClickUtils;
import com.watayouxiang.androidutils.widget.TioToast;

import java.util.Locale;
import java.util.Random;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/12/24
 *     desc   :
 * </pre>
 */
public class PhoneRegisterFragment extends BindingFragment<AccountPhoneRegisterFragmentBinding> implements RegisterContract.View {

    public final ObservableField<String> txt_phone = new ObservableField<>("");
    public final ObservableField<String> txt_code = new ObservableField<>("");
    public final ObservableField<String> txt_nick = new ObservableField<>("");
    public final ObservableField<String> txt_pwd = new ObservableField<>("");
    public final ObservableField<String> txt_icode = new ObservableField<>("");
    public final ObservableField<String> txt_icode_name = new ObservableField<>("");
    public final ObservableField<Boolean> isStartTimer = new ObservableField<>(false);

    private RegisterPresenter presenter;
    private String code;

    @Override
    protected int getContentViewId() {
        return R.layout.account_phone_register_fragment;
    }

    @Override
    protected View statusBar_holder() {
        return binding.statusBar;
    }

    @Override
    protected Integer statusBar_color() {
        return Color.WHITE;
    }

    @Override
    protected Boolean statusBar_lightMode() {
        return true;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        binding.setData(this);
        presenter = new RegisterPresenter(this);
        resetUI();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        presenter.detachView();
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    private void resetUI() {
        // 默认不绑定邮箱
        binding.tvBindEmail.setSelected(false);
        // 验证码登录
        if (!ModuleConfig.ENABLE_SMS_LOGIN) {
            binding.tvCodeLogin.setVisibility(View.INVISIBLE);
        }
    }

    // 密码登录
    public void onClick_topRight(View view) {
        if (!ClickUtils.isViewSingleClick(view)) return;
        LoginActivity.start(getActivity());
        finish();
    }

    // 验证码登录
    public void onClick_codeLogin(View view) {
        if (!ClickUtils.isViewSingleClick(view)) return;
        SmsLoginActivity.start(getActivity());
        finish();
    }

    // 注册
    public void onClick_ok(View view) {
        if (!ClickUtils.isViewSingleClick(view)) return;
        if (code == null) {
            TioToast.showShort("请先获取验证码");
            return;
        }
        if (!code.equals(txt_code.get())) {
            TioToast.showShort("验证码错误");
            return;
        }
        presenter.phoneRegister(txt_phone.get(),
                txt_code.get(),
                txt_nick.get(),
                txt_pwd.get(),
                txt_icode.get(),
                txt_icode_name.get(),
                binding.protocolView.isCheckbox.get());
    }

    // 绑定邮箱
    public void onClick_bindEmail(View view) {
        getRegisterActivity().showPhoneRegisterBindEmailFragment();
    }

    // 获取验证码
    public void onClick_reqPhoneCode(View view) {
        if (!ClickUtils.isViewSingleClick(view)) return;
//        presenter.reqSendSms(getActivity(), txt_phone.get());
        //生成6为随机数
        code = String.valueOf((int) ((Math.random() * 9 + 1) * 100000));
        binding.tvReqPhoneCode.setText(code);
        drawInterferenceLineOnTextView(binding.tvReqPhoneCode);
    }

    public void drawInterferenceLineOnTextView(TextView textView) {
        // 清除旧背景，防止叠加
        textView.setBackgroundResource(R.drawable.wallet_btn_bg_blue_2);

        int width = textView.getWidth();
        int height = textView.getHeight();

        if (width <= 0 || height <= 0) return;

        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);

        // 重新绘制 TextView 内容（验证码文字）
        textView.draw(canvas);

        // 绘制干扰线
        Paint paint = new Paint();
        paint.setColor(Color.RED);
        paint.setStrokeWidth(2);
        Random random = new Random();

        for (int i = 0; i < 5; i++) {
            int x1 = random.nextInt(width);
            int y1 = random.nextInt(height);
            int x2 = random.nextInt(width);
            int y2 = random.nextInt(height);
            canvas.drawLine(x1, y1, x2, y2, paint);
        }

        // 设置新背景
        textView.setBackground(new BitmapDrawable(getResources(), bitmap));
    }

    @Override
    public void onPhoneRegisterSuccess() {
        TioToast.showShort("注册成功，请登录");
        finish();
        LoginActivity.start(getActivity());
    }

    @Override
    public void onSendSmsSuccess() {
        presenter.startCodeTimer(60);
    }

    @Override
    public void onCodeTimerRunning(int second) {
        isStartTimer.set(true);
        binding.tvReqPhoneCode.setText(String.format(Locale.getDefault(), "已发送(%ds)", second));
    }

    @Override
    public void onCodeTimerStop() {
        isStartTimer.set(false);
        binding.tvReqPhoneCode.setText("获取验证码");
    }

    @Override
    public void onRegisterBindEmailSuccess() {

    }

    private RegisterActivity getRegisterActivity() {
        FragmentActivity activity = getActivity();
        if (activity instanceof RegisterActivity) {
            return (RegisterActivity) activity;
        }
        return null;
    }
}
