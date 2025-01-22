package org.example.command.util.net;

import org.example.command.util.functionInterfaces.NetSocket;
import org.example.exception.CommandRuntimeException;
import org.example.net.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

public class TempServer {
    public static void serverRun(Context context, NetSocket fun) {
        final int port = (int) context.getParam("port");
        try (ServerSocket server = new ServerSocket(port)) {
            server.setSoTimeout(5000);
            try (
                    Socket socket = server.accept();
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                    BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
                ) {
                fun.runNetIO(context, out, in);
            }

        } catch (SocketTimeoutException e){
            throw new CommandRuntimeException("客户端连接超时!");
        } catch (IOException e) {
            throw new CommandRuntimeException("连接失败!");
        }
    }

    public static void test(Context context, PrintWriter out, BufferedReader in) throws IOException{
        System.out.println(in.readLine());
        System.out.println(context.getParam("name") + ": 收到收到!");
        out.println(context.getParam("name") + ": 收到收到!");
    }
}