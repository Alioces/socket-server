package org.example.net.socket.request;

import org.example.net.socket.SocketRequest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class HttpRequest implements SocketRequest {

    /**
     * 创建请求信息的方法
     *
     * @param in 输入流，用于读取请求内容
     * @return 返回封装好的请求信息对象
     * @throws IOException 如果发生I/O错误
     */
    @Override
    public RequestInfo createRequest(InputStream in) throws IOException {
        System.out.println("开始处理请求！");
        BufferedReader reader = new BufferedReader(new InputStreamReader(in));
        // 读取请求行，创建RequestInfo对象并添加请求行信息
        RequestInfo request = new RequestInfo();
        request.addRequestLine(reader.readLine());

        // 读取标头
        String inputLine;
        while ((inputLine = reader.readLine()) != null) {
            request.addRequestBody(inputLine);
        }

        // 打印请求
        System.out.println("线程 " + Thread.currentThread().getName() + " 正在处理！");
        System.out.println("请求内容");
        System.out.println(request.getRequestLine());
        System.out.println(request.getRequestBody());

        return request;
    }
}
