package org.example;

import org.example.net.socket.tcp.httpServer.client.FileClient;
import org.example.net.socket.tcp.httpServer.client.Client;

import java.io.*;
import java.net.*;
import java.util.Arrays;

public class HttpServer {
    // 定义服务器端口号
    private static final int PORT = 8080;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            // 输出服务器正在运行的端口号
            System.out.println("HTTP 服务器正在 端口 上运行 " + PORT);
            // 输出启动参数
            System.out.println(Arrays.toString(args));

            while (true) {
                // 接受客户端连接
                Socket clientSocket = serverSocket.accept();
                // 创建新线程处理客户端请求
                new Thread(getClinet(args, clientSocket)).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 根据启动参数创建不同的客户端处理器
    public static Client getClinet(String[] args, Socket clientSocket){
        switch (args[0]){
            case "file" -> {
                // 如果启动参数为file，则创建文件客户端处理器
                return new FileClient(clientSocket);
            }
            default -> {
                // 否则创建普通客户端处理器
                return new Client(clientSocket);
            }
        }
    }
}