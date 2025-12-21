package org.example.net.socket.tcp.client.listenClient;

import lombok.Getter;
import lombok.Setter;
import org.example.net.socket.SocketClient;
import org.example.net.socket.SocketDelegationClient;

import java.io.*;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class ListenLoopClient extends ListenClient implements SocketDelegationClient {
    @Getter
    @Setter
    private int heartbeatInterval = 30000;

    private boolean running = true;

    public ListenLoopClient(Socket clientSocket, SocketClient socketClient) {
        super(clientSocket,socketClient);
    }

    /**
     * Runs this operation.
     */
    @Override
    public void run() {
        try (
                OutputStream out = clientSocket.getOutputStream();
                InputStream in = clientSocket.getInputStream();
                // 读取标准输入流
                BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("创建成功！");
            clientSocket.setSoTimeout(heartbeatInterval);

            while (running){
                try {
                    dispose(socketRequest.createRequest(in), socketClient, clientSocket, out);
                }catch (SocketTimeoutException e){
                    System.out.println(Thread.currentThread().getName() + ": 心跳超时,关闭链接");
                    running = false;
                }
            }

            // 关闭套接字
            clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
