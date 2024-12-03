package org.example.net.socket.tcp.httpServer;

import java.io.*;
import java.net.*;

public class HttpServer {
    private static final int PORT = 8080;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("HTTP 服务器正在 端口 上运行 " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static class ClientHandler implements Runnable {
        private final Socket clientSocket;

        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }

        @Override
        public void run() {
            try (
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
            ) {
                String inputLine;
                StringBuilder requestBuilder = new StringBuilder();

                // 阅读请求行
                inputLine = in.readLine();
                requestBuilder.append(inputLine).append("\r\n");

                // 读取标头
                while (!(inputLine = in.readLine()).isEmpty()) {
                    requestBuilder.append(inputLine).append("\r\n");
                }

                // 打印请求
                System.out.println("线程 " + Thread.currentThread().getName() + " 正在处理！");
                System.out.println("请求内容");
                System.out.println(requestBuilder);

                // 准备简单的 HTTP 响应
                String response = "HTTP/1.1 200 OK\r\n" +
                                  "Content-Type: text/html; charset=UTF-8\r\n" +
                                  "Content-Length: " + ("<html><body><h1>Hello, World!</h1></body></html>").length() + "\r\n" +
                                  "\r\n" +
                                  "<html><body><h1>Hello, World!</h1></body></html>";

                // 发送响应
                out.println(response);

                // 关闭套接字
                clientSocket.close();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}