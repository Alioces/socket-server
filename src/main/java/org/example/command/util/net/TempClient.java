package org.example.command.util.net;

import org.example.command.util.functionInterfaces.NetSocket;
import org.example.exception.CommandRuntimeException;
import org.example.net.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class TempClient {
    public static void clientRun(Context context, NetSocket fun) {
        final String ip = (String) context.getParam("ip");
        final int port = (Integer) context.getParam("port");
        try (Socket socket = new Socket(ip, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
             ) {
            fun.runNetIO(context,out,in);
        } catch (IOException e) {
            throw new CommandRuntimeException("连接失败!");
        }
    }

    public static void test(Context context ,PrintWriter out ,BufferedReader in) throws IOException {
        out.println(context.getParam("name") + ": 发起测试 收到回复!!!");
        System.out.println(context.getParam("name") + ": 发起测试 收到回复!!!");
        System.out.println(in.readLine());
    }
}