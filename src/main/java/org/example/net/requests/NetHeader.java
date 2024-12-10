package org.example.net.requests;

import lombok.Getter;
import lombok.Setter;
import okhttp3.Headers;

//使用单例模式 进行相关数据保存
@Setter
@Getter
public class NetHeader {
    @Getter
    private static NetHeader netHeader = new NetHeader();

    private Headers headers;

    private NetHeader(){

    }
}
