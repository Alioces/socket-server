package org.example.command.implement;

import org.example.annotation.CommandName;
import org.example.command.ServerCommand;
import org.example.command.ClientCommand;
import org.example.command.Command;
import org.example.net.Context;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

@CommandName(name = "file")
public class FileCommand extends Command implements ServerCommand, ClientCommand {

    private static String serverFilePath = null;

    private static String clientFilePath = null;

    /**
     * 当在客户端环境下执行
     */
    @Override
    public void doClient() {
        final String ip = (String) getCommandContext().getParam("ip");
        final int port = (Integer) getCommandContext().getParam("port");

        if (serverFilePath == null || clientFilePath == null){
            Client.clientRun(getCommandContext(),(context, out, in) -> {
                serverFilePath = in.readLine();
                clientFilePath = (String) getCommandContext().getParam("filePath");
                out.println(clientFilePath);
            });
        }

        if (getArgs().length < 1){
            System.out.println("文件命令 没有选项！");
            return;
        }

        switch (getArgs()[0].toLowerCase()){
            case "test"->{
                Client.clientRun(getCommandContext(),Client::test);
                System.out.println("服务器 当前文件路径: " + serverFilePath);
                System.out.println("客户端 当前文件路径: " + clientFilePath);
            }
            case "s-path" -> System.out.println("服务器 当前文件路径: " + serverFilePath);
            case "s-list" -> Client.clientRun(getCommandContext(),(context, out, in) -> {

            });
            case "c-path" -> System.out.println("客户端 当前文件路径: " + clientFilePath);
            case "c-list" ->{

            }
            default -> System.out.println("没有这个选项！");
        }
    }

    /**
     * 当在服务器环境下执行
     */
    @Override
    public void doServer() {
        final int port = (int) getCommandContext().getParam("port");

        if (clientFilePath == null || serverFilePath == null){
            Server.serverRun(getCommandContext(),(context, out, in) -> {
                serverFilePath = (String) getCommandContext().getParam("filePath");
                out.println(serverFilePath);
                clientFilePath = in.readLine();
            });
        }

        if (getArgs().length < 1){
            System.out.println("文件命令 没有选项！");
            return;
        }

        switch (getArgs()[0].toLowerCase()){
            case "test" ->{
                Server.serverRun(getCommandContext(),Server::test);
                System.out.println("服务器 当前文件路径: " + serverFilePath);
                System.out.println("客户端 当前文件路径: " + clientFilePath);
            }
            case "s-list" ->{
                Server.serverRun(getCommandContext(),(context, out, in) -> {

                });
            }
            default -> {
                System.out.println("没有这个选项！");
            }
        }
    }
}

@FunctionalInterface
interface NetSocket{
    void runNetIO(Context context ,PrintWriter out ,BufferedReader in) throws IOException;
}

class Server {
    public static void serverRun(Context context,NetSocket fun) {
        final int port = (int) context.getParam("port");
        try(ServerSocket server = new ServerSocket(port);
            Socket socket = server.accept();
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
            ) {
            fun.runNetIO(context,out,in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void test(Context context, PrintWriter out, BufferedReader in) throws IOException{
        System.out.println(in.readLine());
        System.out.println(context.getParam("name") + ": 收到收到!");
        out.println(context.getParam("name") + ": 收到收到!");
    }

    public static void scanFolder(){

    }
}

class Client {
    public static void clientRun(Context context,NetSocket fun) {
        final String ip = (String) context.getParam("ip");
        final int port = (Integer) context.getParam("port");
        try (Socket socket = new Socket(ip, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
             ) {
            fun.runNetIO(context,out,in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void test(Context context ,PrintWriter out ,BufferedReader in) throws IOException {
        out.println(context.getParam("name") + ": 发起测试 收到回复!!!");
        System.out.println(context.getParam("name") + ": 发起测试 收到回复!!!");
        System.out.println(in.readLine());
    }
}

