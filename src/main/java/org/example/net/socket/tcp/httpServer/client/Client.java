package org.example.net.socket.tcp.httpServer.client;

import org.example.net.socket.tcp.httpServer.request.RequestInfo;

import java.io.*;
import java.net.Socket;

public class Client implements Runnable {
    // 客户端套接字
    private final Socket clientSocket;

    // 请求信息
    protected RequestInfo request = new RequestInfo();

    // 构造函数，传入客户端套接字
    public Client(Socket socket) {
        this.clientSocket = socket;
    }

    // 实现Runnable接口的run方法
    @Override
    public void run() {
        try (
                // 读取客户端输入流
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                // 写入客户端输出流
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                // 读取标准输入流
                BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in))) {
            // 读取请求行
            request.addRequestLine(in.readLine());

            // 读取标头
            String inputLine;
            while (!(inputLine = in.readLine()).isEmpty()) {
                request.addRequestBody(inputLine);
            }

            // 打印请求
            System.out.println("线程 " + Thread.currentThread().getName() + " 正在处理！");
            System.out.println("请求内容");
            System.out.println(request.getRequestLine());
            System.out.println(request.getRequestBody());

            // 发送响应
            out.println(this.getResponse());
            if (isOutEnd()) {
                outEnd(clientSocket.getOutputStream());
            }

            // 关闭套接字
            clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * 返回响应响应内容
     * 
     * @return HTTP 响应
     */
    protected String getResponse() {
        // 准备简单的 HTTP 响应
        String response = "HTTP/1.1 200 OK\r\n" +
                "Content-Type: text/html; charset=UTF-8\r\n" +
                "Content-Length: " + ("<html><body><h1>Hello, World!</h1></body></html>").length() + "\r\n" +
                "\r\n" +
                "<html><body><h1>Hello, World!</h1></body></html>";

        return response;
    }

    /**
     * 发送响应后的操作
     */
    protected void outEnd(OutputStream out) {

    }

    /**
     * 是否需要后续操作
     */
    protected boolean isOutEnd() {
        return false;
    }
}