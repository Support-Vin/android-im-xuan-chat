package com.tiocloud.chat.feature.splash;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.tiocloud.chat.R;
import com.tiocloud.chat.constant.TioConfig;
import com.watayouxiang.androidutils.widget.TioToast;
import com.watayouxiang.httpclient.preferences.HttpCache;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class IpActivity extends AppCompatActivity {

    private OkHttpClient mClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ip_activity);

        mClient = new OkHttpClient.Builder().hostnameVerifier(new HostnameVerifier() {
            @Override
            public boolean verify(String s, SSLSession sslSession) {
                return true;
            }
        }).build();

        Request request = new Request.Builder().url("https://apics.lsoeoqnwis.net.cn/mytio/domain/list").build();

        mClient.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.i("yx===", "onFailure: "+e.getMessage());
                TioToast.showShort("网络请求失败"+e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (response.isSuccessful()){
                    String txtContent = response.body().string();
                    Log.i("yx===", "onResponse: "+txtContent);
                    JSONObject jsonObject = null;
                    try {
                        jsonObject = new JSONObject(txtContent);
                        boolean ok = jsonObject.getBoolean("ok");
                        if (ok){
                            initIp(jsonObject);

                        }else {
                            TioToast.showShort("请求错误");
                        }

                    } catch (JSONException e) {
                        TioToast.showShort("解析失败");
                        throw new RuntimeException(e);
                    }
                }else {
                    TioToast.showShort("请求失败");
                }
            }
        });
    }
    private void initIp(JSONObject jsonObject) {
        JSONObject data = null;
        try {
            data = jsonObject.getJSONObject("data");
            String checkPath = data.getString("checkPath");

            JSONArray domains = data.getJSONArray("domains");
            List<Integer> numbers = new ArrayList<>(); // 创建一个List用来定义数
            Random rand = new Random(); // 创建一个Random对象
            if (domains.length() > 0){
                for (int i = 0; i < domains.length(); i++) {
                    numbers.add(i);
                }
                int randomNum = numbers.get(rand.nextInt(numbers.size())); // 生成随机索引;

                JSONObject jsonObject1 = domains.getJSONObject(randomNum);
                JSONArray domain = jsonObject1.getJSONArray("domain");
                List<Integer> numbers2 = new ArrayList<>(); // 创建一个List用来定义数
                for (int j = 0; j < domain.length(); j++){
                    numbers2.add(j);
                }
                int randomNum2 = numbers2.get(rand.nextInt(numbers2.size())); // 生成随机索引;
                String s = domain.getString(randomNum2);
                Log.i("yx===", "initIp: "+s+checkPath);
                Request req= new Request.Builder().url(s+checkPath).build();

                mClient.newCall(req).enqueue(new Callback() {
                    @Override
                    public void onFailure(@NonNull Call call, @NonNull IOException e) {
                        Log.i("yx===", "onFailure: "+e.getMessage());
                        TioToast.showShort("网络请求失败"+e.getMessage());
                    }

                    @Override
                    public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                        if (response.isSuccessful()){
                            String txtContent = response.body().string();

                            JSONObject jsonObject2 = null;
                            try {
                                jsonObject2 = new JSONObject(txtContent);

                                boolean ok1 = jsonObject2.getBoolean("ok");
                                if (ok1){
                                    TioConfig.BASE_URL = s;
                                    HttpCache.TIO_BASE_URL = s;
                                    HttpCache.BASE_URL = s;
                                    Intent intent = new Intent(IpActivity.this, SplashActivity.class);
                                    startActivity(intent);
                                    finish();
                                }else {
                                    initIp(jsonObject);
                                }
                            } catch (JSONException e) {
                                // 处理网络请求失败的情况
                                TioToast.showShort("解析失败");
                                throw new RuntimeException(e);
                            }

                        }else {
                            TioToast.showShort("请求失败");
                        }
                    }
                });
            }else {
                TioToast.showShort("地址为空");
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}