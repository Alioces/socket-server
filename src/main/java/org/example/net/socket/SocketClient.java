package org.example.net.socket;

import org.example.net.socket.request.RequestInfo;

import java.io.OutputStream;

public interface SocketClient {
    /**
     * 发送响应后的操作
     */
    default void outEnd(OutputStream out) {
    }

    /**
     * 是否需要后续操作
     */
    default boolean isOutEnd() {
        return false;
    }

    /**
     * 获取响应信息的方法
     * @return 返回一个字符串类型的响应信息
     */
    String getResponse(RequestInfo request);
}
