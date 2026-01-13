package com.tiocloud.newpay.feature.paypwd_find;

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

import com.blankj.utilcode.util.FragmentUtils;
import com.blankj.utilcode.util.StringUtils;
import com.tiocloud.newpay.R;
import com.tiocloud.newpay.databinding.WalletFindPayPwdFragmentOneBinding;
import com.watayouxiang.androidutils.page.MvpFragment;
import com.watayouxiang.androidutils.utils.ClickUtils;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.model.response.UserCurrResp;

import java.util.Locale;
import java.util.Random;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2021/03/08
 *     desc   :
 * </pre>
 */
public class FindPayPwdFragmentOne extends MvpFragment<FragmentOnePresenter, WalletFindPayPwdFragmentOneBinding> implements FragmentOneContract.View {

    public final ObservableField<String> txt_phone = new ObservableField<>("");
    public final ObservableField<String> txt_code = new ObservableField<>("");
    public final ObservableField<String> txt_tip_phone = new ObservableField<>("");// 158****8765
    public final ObservableField<Boolean> isStartTimer = new ObservableField<>(false);
    private String code;

    public static FindPayPwdFragmentOne getInstance() {
        return new FindPayPwdFragmentOne();
    }

    @Override
    protected int getContentViewId() {
        return R.layout.wallet_find_pay_pwd_fragment_one;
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
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        binding.setData(this);
        presenter.init();
    }

    @Override
    public FragmentOnePresenter newPresenter() {
        return new FragmentOnePresenter(this);
    }

    // 获取验证码
    public void onClick_reqPhoneCode(View view) {
        if (!ClickUtils.isViewSingleClick(view)) return;
//        presenter.reqSendSms(txt_phone.get());
        //获取六位随机数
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

    // 下一步
    public void onClick_next(View view) {
        if (!ClickUtils.isViewSingleClick(view)) return;
        if (code == null) {
            TioToast.showShort("请获取验证码");
            return;
        }
        String smsCode = binding.etCode.getText().toString().trim();
        if (!code.equals(smsCode)) {
            TioToast.showShort("验证码错误");
            return;
        }

        FindPayPwdActivity activity = (FindPayPwdActivity) getActivity();
        activity.setSmsCode(smsCode);

        FragmentUtils.replace(this, FindPayPwdFragmentTwo.getInstance());
    }

    @Override
    public void onUserCurrResp(UserCurrResp resp) {
        String phone = resp.loginname;

        txt_phone.set(phone);

        // 158****8765
        String showPhone = null;
        if (phone.length() == 11) {
            String start = phone.substring(0, 3);
            String end = phone.substring(phone.length() - 4);
            showPhone = StringUtils.format("%s****%s", start, end);
        }
        if (showPhone != null) {
            txt_tip_phone.set(showPhone);
        }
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
}
