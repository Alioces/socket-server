package org.example;

import org.example.net.socket.SocketClient;
import org.example.net.socket.SocketDelegationClient;
import org.example.net.socket.SocketRequest;
import org.example.net.socket.request.HttpRequest;
import org.example.net.socket.request.JsonSocketRequest;
import org.example.net.socket.tcp.client.jsonServer.JsonClient;
import org.example.net.socket.tcp.client.listenClient.ListenClient;
import org.example.net.socket.tcp.client.listenClient.ListenLoopClient;
import org.example.net.socket.tcp.client.httpServer.FileClient;
import org.example.net.socket.tcp.client.listenClient.ListenSingleClient;

import java.io.*;
import java.net.*;
import java.util.Arrays;

public class HttpServer {
    // 定义服务器端口号
    private static int port = 8080;

    public static void main(String[] args) {
        startHttpFileServer(args);
    }

    private static void startHttpFileServer(String[] args) {

        port = Integer.parseInt(args[0]);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            // 输出服务器正在运行的端口号
            System.out.println("HTTP 服务器正在 端口 上运行 " + port);
            // 输出启动参数
            System.out.println(Arrays.toString(args));

            while (true) {
                // 接受客户端连接
                Socket clientSocket = serverSocket.accept();
                // 创建新线程处理客户端请求
                SocketDelegationClient delegationClient = getSocketDelegationClient(args,clientSocket,getClinet(args));
                new Thread(delegationClient).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // 根据启动参数创建不同的客户端处理器
    public static SocketClient getClinet(String[] args){
        String[] subArgs = args[2].split(":");
        SocketClient client = new FileClient();

        switch (subArgs[0]){
            // 如果启动参数为file，则创建文件客户端处理器
            case "file" -> client = new FileClient();
            // 如果启动参数为 test，则创建测试化json 处理器
            case "test" -> client = new JsonClient();
            case "json" -> client = new JsonClient();
        }

        return client;
    }
    public static SocketDelegationClient getSocketDelegationClient(String[] args,Socket clientSocket,SocketClient client){
        String[] subArgs = args[1].split(":");

        ListenClient delegationClient = new ListenSingleClient(clientSocket,client);

        switch (subArgs[0]){
            case "loop" -> delegationClient = new ListenLoopClient(clientSocket,client);
            case "single" -> delegationClient = new ListenSingleClient(clientSocket,client);
        }

        if (subArgs.length < 2){
            return delegationClient;
        }

        switch (subArgs[1]){
            case "http" -> delegationClient.setSocketRequest(new HttpRequest());
            case "socket" -> delegationClient.setSocketRequest(new SocketRequest() {});
            case "json" -> delegationClient.setSocketRequest(new JsonSocketRequest());
        }

        return delegationClient;
    }
}