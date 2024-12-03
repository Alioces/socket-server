package org.example.net.socket.tcp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class SocketClient {
    public static void main(String[] args) throws IOException {
        System.out.println("尝试建立连接!");
        Socket client = new Socket("localhost",6666);
        System.out.println("连接建立成功！");

        PrintWriter out = new PrintWriter(client.getOutputStream(),true);
        BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));

        String messages;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("开始接受信息:  ");
        while ((messages = bufferedReader.readLine()) != null){
            out.println(messages);
            System.out.println(in.readLine());
        }
    }
}
