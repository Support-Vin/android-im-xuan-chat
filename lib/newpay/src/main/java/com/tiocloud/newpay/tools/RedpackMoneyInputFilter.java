package com.tiocloud.newpay.tools;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;

/**
 * <pre>
 *     author : TaoWang
 *     e-mail : watayouxiang@qq.com
 *     time   : 2020/11/09
 *     desc   :
 *
 *     https://blog.csdn.net/jwmxxx/article/details/77531702
 *     https://blog.csdn.net/guangdeshishe/article/details/93888388
 * </pre>
 */
public class RedpackMoneyInputFilter implements InputFilter {
    private final EditText etTxt;

    public RedpackMoneyInputFilter(EditText etTxt) {
        this.etTxt = etTxt;
    }



    @Override
    public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
        // 构造新字符串：模拟输入后的内容
        String input = dest.toString();
        String newText = input.substring(0, dstart) + source.toString() + input.substring(dend);

        // 如果是删除操作，允许继续处理
        if (source.length() == 0) {
            return null;
        }

        // 检查是否包含小数点
        if (newText.contains(".")) {
            return ""; // 不允许输入小数点
        }

        // 检查是否为纯数字
        if (!newText.matches("\\d*")) {
            return ""; // 非数字字符禁止输入
        }

        // 如果为空字符串或全0，则禁止
        if (newText.isEmpty() || newText.equals("0")) {
            return ""; // 最低必须为1
        }

        // 检查是否小于1
        try {
            int value = Integer.parseInt(newText);
            if (value < 1) {
                return ""; // 小于1禁止输入
            }
        } catch (NumberFormatException e) {
            return ""; // 解析失败也禁止
        }

        return null; // 符合条件，允许输入
    }

}
