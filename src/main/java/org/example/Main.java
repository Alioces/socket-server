package org.example;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.example.net.http.Http;
import org.example.net.http.NetHeader;
import org.example.pojo.User;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        User user = new User();
        user.setUsername("14728115437");
        user.setPassword("123456");

        String jsonData = JSON.toJSONString(user);
        System.out.println(jsonData);
        RequestBody requestBody = RequestBody.create(MediaType.get("application/json"),jsonData);

        Request request = new Request.Builder()
                .url("http://124.93.196.45:10001/dev-api/login")
                .post(requestBody)
                .build();


        Http http = Http.getHttp();
        http.setRequest(request);
        http.run(data -> {
            JSONObject jsonObject = JSON.parseObject(data);

            Headers headers = new Headers.Builder()
                    .add("Authorization","Bearer " + jsonObject.get("token"))
                    .build();
            NetHeader.getNetHeader().setHeaders(headers);
            System.out.println(headers);
        });

        System.out.println(NetHeader.getNetHeader().getHeaders());
    }
}