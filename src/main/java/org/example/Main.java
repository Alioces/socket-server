package org.example;

import org.example.command.util.Command;
import org.example.command.util.CommandParsing;
import org.example.command.file.FileCommand;
import org.example.exception.CommandRuntimeException;
import org.example.net.Context;
import org.example.net.server.NetServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main {

    private static final Context appContext = new Context();

    public static void main(String[] args){
        try {
            switch (args[0]) {
                case "client" -> startClient(args[1],args[2], Integer.parseInt(args[3]));
                case "server" -> startServer(args[1], Integer.parseInt(args[2]));
                default -> System.out.println("错误参数!");
            }
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("在使用时没有提供足够的命令参数!!!");
        }
    }

    private static void startServer(String name, int port) {
        Thread server = new Thread(new NetServer(port, name));

        server.setDaemon(true);
        server.start();

        Scanner in = new Scanner(System.in);
        while (!"exit".equals(in.next())){

        }
    }

    private static void startClient(String name, String ip, int port) {
        System.out.println("尝试建立连接!");
        try (Socket client = new Socket(ip, port)) {
            System.out.println("连接建立成功！");

            processMessages(name,client,ip,port);
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void processMessages(String name,Socket client ,String ip,int port) throws IOException {
        try (PrintWriter out = new PrintWriter(client.getOutputStream(), true);BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()))) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("开始接受信息:  ");
            out.println(name);

            String messages;
            System.out.printf("[ %s ]:", name);
            messages = bufferedReader.readLine();
            do {
                out.println(messages);

                CommandParsing.PARSING
                        .parsingText(messages)
                        .serverInit(command -> {
                            try {
                                command.getCommandContext().addParam("port", Integer.valueOf(in.readLine()));
                            } catch (IOException ignored) {
                            }
                        })
                        .clientInit(command -> {
                            command.getCommandContext().addParam("name", name);
                            command.getCommandContext().addParam("ip", ip);
                        })
                        .commandTypeInit(FileCommand.class, command -> {
                            command.getCommandContext().addParam("filePath", "E:\\wudu\\Documents\\java\\OKHttp\\static\\client");
                            //command.getCommandContext().addParam("filePath", System.getProperty("user.dir"));
                        })
                        .execute(Command.CLIENT_MODE)
                        .capture(CommandRuntimeException.class,e -> System.out.println(e.getMessage()));

                if (CommandParsing.PARSING.isCommand(messages)) {
                    System.out.printf("[ %s ]:", name);
                    continue;
                }

                System.out.println(in.readLine());
                System.out.printf("[ %s ]:", name);
            } while ((messages = bufferedReader.readLine()) != null && !"exit".equals(messages));
        }
    }
}
