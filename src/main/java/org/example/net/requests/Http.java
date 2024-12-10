package org.example.net.requests;

import lombok.Getter;
import lombok.Setter;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;

//使用单例模式进行发送请求
@Getter
@Setter
public class Http {
    private Request request;

    @Getter
    private static Http http = new Http();

    private Http(){}

    public void run(HttpData fun){
        OkHttpClient client = new OkHttpClient();
        try {
            Response response = client.newCall(request).execute();
            if (response.isSuccessful() && response.body() != null){
                fun.execute(response.body().string());
            }else {
                throw new RuntimeException(response.code() + " 请求失败!");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
