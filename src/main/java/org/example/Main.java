package org.example;

import org.example.command.ClientCommand;
import org.example.command.Command;
import org.example.command.CommandParsing;
import org.example.net.server.Server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        switch (args[0]) {
            case "client" -> startClient(args[1]);
            case "server" -> startServer(81,args[1]);
            default -> System.out.println("错误参数!");
        }
    }

    private static void startServer(int port, String name) {
        Thread server = new Thread(new Server(port, name));

        server.setDaemon(true);
        server.start();

        Scanner in = new Scanner(System.in);
        while (!"exit".equals(in.next())){

        }
    }

    private static void startClient(String name) {
        System.out.println("尝试建立连接!");
        try (Socket client = new Socket("localhost", 81)) {
            System.out.println("连接建立成功！");

            processMessages(name,client);
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void processMessages(String name,Socket client) throws IOException {
        try (PrintWriter out = new PrintWriter(client.getOutputStream(), true);BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
            System.out.println("开始接受信息:  ");
            out.println(name);

            String messages;
            System.out.printf("[ %s ]:", name);
            while ((messages = bufferedReader.readLine()) != null && !"exit".equals(messages)) {
                out.println(messages);

                CommandParsing.PARSING.parsingText(messages,command -> {
                    if (command instanceof ClientCommand){
                        command.getCommandContext().addParam("type", Command.CLIENT_MODE);
                        command.getCommandContext().addParam("name", name);
                        ((ClientCommand) command).doClient();
                        return;
                    }
                    command.execute();
                });

                System.out.println(in.readLine());
                System.out.printf("[ %s ]:", name);
            }
        }
    }
}
