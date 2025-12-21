package org.example.net.socket.request;

import org.example.net.socket.SocketRequest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class JsonSocketRequest implements SocketRequest {
    /**
     * 创建请求信息的方法
     *
     * @param in 输入流，用于读取请求内容
     * @return 返回封装好地请求信息对象
     * @throws IOException 如果发生I/O错误
     */
    @Override
    public RequestInfo createRequest(InputStream in) throws IOException {
        // 打印开始处理请求的日志
        System.out.println("开始处理请求！");
        // 创建请求信息对象并添加请求体
        RequestInfo request = new RequestInfo();

        InputStreamReader reader = new InputStreamReader(in);
        // 读取标头
        char ch;
        int left = 0;
        int right = 0;
        StringBuffer json = new StringBuffer();
        do {
            ch = (char) reader.read();
            switch (ch){
                case '{' -> left++;
                case '}' -> right++;
            }
            json.append(ch);
        }while (left != right && ch != -1);

        if (left == 0 && right == 0){
            throw new IOException("读取不到信息");
        }

        request.addRequestBody(json.toString());
        // 打印请求处理的相关信息
        System.out.println("线程 " + Thread.currentThread().getName() + " 正在处理！");
        System.out.println("请求内容");
        System.out.println(request.getRequestLine());
        System.out.println(request.getRequestBody());

        // 返回封装好地请求信息对象
        return request;
    }
}
