package org.example.net.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client implements Runnable{

    private final Socket clientSocket;

    private String clientName;

    private String serverName;

    public Client(Socket clientSocket) {
        this.serverName = "server";
        this.clientSocket = clientSocket;
    }

    public Client(Socket clientSocket, String serverName){
        this(clientSocket);
        this.serverName = serverName;
    }

    /**
     * When an object implementing interface {@code Runnable} is used
     * to create a thread, starting the thread causes the object's
     * {@code run} method to be called in that separately executing
     * thread.
     * <p>
     * The general contract of the method {@code run} is that it may
     * take any action whatsoever.
     *
     * @see Thread#run()
     */
    @Override
    public void run() {
        try (PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String line;
            this.clientName = in.readLine();

            while (true) {
                line = in.readLine();
                if (line != null) {
                    System.out.println("客户端[ " + clientName + " ]：" + line);
                }
                out.println("服务器[ " + serverName + " ]： " + line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
