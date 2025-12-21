package org.example.net.socket.tcp.client.listenClient;

import org.example.net.socket.SocketClient;
import org.example.net.socket.SocketDelegationClient;
import org.example.net.socket.request.RequestInfo;

import java.io.*;
import java.net.Socket;

public class ListenSingleClient extends ListenClient implements SocketDelegationClient {

    // 请求信息
    protected RequestInfo request = new RequestInfo();

    // 构造函数，传入客户端套接字
    public ListenSingleClient(Socket socket, SocketClient socketClient) {
        super(socket, socketClient);
    }

    // 实现Runnable接口的run方法
    @Override
    public void run() {
        try (
               OutputStream out = clientSocket.getOutputStream();
               InputStream in = clientSocket.getInputStream();
                // 读取标准输入流
                BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("创建成功！");
            dispose(socketRequest.createRequest(in), socketClient, clientSocket, out);
            // 关闭套接字
            clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}