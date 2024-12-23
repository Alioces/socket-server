package org.example.net.client;

import org.example.command.CommandParsing;
import org.example.command.ServerCommand;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class NetClient implements Runnable{

    private final Socket clientSocket;

    private String clientName;

    private String serverName;

    public NetClient(Socket clientSocket) {
        this.serverName = "server";
        this.clientSocket = clientSocket;
    }

    public NetClient(Socket clientSocket, String serverName){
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

            while ((line = in.readLine()) != null) {
                System.out.println("客户端[ " + clientName + " ]:" + line);

                CommandParsing.PARSING.parsingText(line, command -> {
                    if (command instanceof ServerCommand){
                        int port = clientSocket.getLocalPort() + 1;

                        out.println(port);
                        command.getCommandContext().addParam("name", serverName);
                        command.getCommandContext().addParam("port", port);
                        command.getCommandContext().addParam("filePath", "E:\\wudu\\Documents\\java\\OKHttp\\static\\server");
//                        command.getCommandContext().addParam("filePath", System.getProperty("user.dir"));
                        ((ServerCommand) command).doServer();
                        return;
                    }

                    command.execute();
                });

                if (CommandParsing.PARSING.isCommand(line)){
                    continue;
                }

                out.println("[ " + serverName + " ]:" + line);
            }

            System.out.println("客户端[ " + clientName + " ]:主动断开连接！");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
