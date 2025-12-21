package org.example.net.socket;

import org.example.net.socket.request.RequestInfo;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**
 * SocketDelegationClient 接口，实现了 Runnable 接口，用于处理客户端请求的委托
 */
public interface SocketDelegationClient extends Runnable {

    /**
     * 处理请求并返回响应结果的方法
     * @param request 客户端请求信息对象
     * @param socketClient Socket客户端对象，用于处理具体的通信逻辑
     * @param clientSocket 与客户端建立的Socket连接
     * @param out 用于向客户端输出响应数据的PrintWriter对象
     * @throws IOException 可能发生的IO异常
     */
    default void dispose(RequestInfo request, SocketClient socketClient, Socket clientSocket, OutputStream out) throws IOException {
        // 打印开始处理请求的日志信息
        System.out.println("开始处理请求！");
        PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(out,"GBK"),true);
        // socket 客户端的响应结果
        String d = socketClient.getResponse(request);
        System.out.println(d);
        printWriter.write(d);
        printWriter.println();
        if (socketClient.isOutEnd()) {
            socketClient.outEnd(clientSocket.getOutputStream());
        }
    }
}
