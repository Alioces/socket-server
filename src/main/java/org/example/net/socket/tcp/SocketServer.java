package org.example.net.socket.tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Date;

public class SocketServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(6666);
        Date startTime = new Date();
        System.out.printf("[ %s ]服务端已经建立！正在监听端口: %s.%n", startTime,serverSocket.getLocalPort());
        Socket socket = serverSocket.accept();
        System.out.printf("[ %s ]客户端端已经建立%n", startTime);

        PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String line;
        while (true){
            line = in.readLine();
            if (line != null) {
                System.out.println("客户端：" + line);
            }
            out.println("服务器： " + line);
        }
    }
}
