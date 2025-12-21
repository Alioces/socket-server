package org.example.net.socket;

import org.example.net.socket.request.RequestInfo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Scanner;

/**
 * SocketRequest接口
 * 定义了创建请求的方法
 */
public interface SocketRequest {

    /**
     * 创建请求信息的方法
     * @param in 输入流，用于读取请求内容
     * @return 返回封装好地请求信息对象
     * @throws IOException 如果发生I/O错误
     */
    default RequestInfo createRequest(InputStream in) throws IOException {
        // 打印开始处理请求的日志
        System.out.println("开始处理请求！");
        // 创建请求信息对象并添加请求体
        RequestInfo request = new RequestInfo();

        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        // 读取标头
        String line;
        while (!(line = reader.readLine()).isEmpty()){
            request.addRequestBody(line);
        }

        // 打印请求处理的相关信息
        System.out.println("线程 " + Thread.currentThread().getName() + " 正在处理！");
        System.out.println("请求内容");
        System.out.println(request.getRequestLine());
        System.out.println(request.getRequestBody());

        // 返回封装好地请求信息对象
        return request;
    }
}
