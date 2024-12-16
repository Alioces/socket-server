package org.example;

import org.example.net.client.FileClient;
import org.example.net.server.FileServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        switch (args[0]) {
            case "client" -> startClient();
            case "server" -> startServer();
            default -> {
                System.out.println("错误参数!");
            }
        }
    }

    private static void startServer() {
        Thread server = new Thread(new FileServer());

        server.setDaemon(true);
        server.start();

        Scanner in = new Scanner(System.in);
        while (true){
            if ("exit".equals(in.next())) {
                break;
            }
        }
    }

    private static void startClient() {
        System.out.println("尝试建立连接!");
        try (Socket client = new Socket("localhost", 81)) {
            System.out.println("连接建立成功！");

            try (PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));

                String messages;
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
                System.out.println("开始接受信息:  ");
                while ((messages = bufferedReader.readLine()) != null && !"exit".equals(messages)) {
                    out.println(messages);
                    System.out.println(in.readLine());
                }
            }

        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
