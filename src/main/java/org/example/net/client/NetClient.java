package org.example.net.client;

import org.example.command.util.Command;
import org.example.command.util.CommandParsing;
import org.example.command.file.FileCommand;
import org.example.exception.CommandRuntimeException;
import org.example.net.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class NetClient implements Runnable{

    private final Context clientContext = new Context();

    private final Socket clientSocket;

    private String clientName;

    private String serverName;

    public NetClient(Socket clientSocket) {
        this.clientContext.addParam("clientName", null);
        this.clientContext.addParam("serverName", "server");
        this.clientContext.addParam("filePath", "E:\\wudu\\Documents\\java\\OKHttp\\static\\server");

        this.clientSocket = clientSocket;
    }

    public NetClient(Socket clientSocket, String serverName){
        this(clientSocket);
        this.serverName = serverName;
        this.clientContext.addParam("serverName",serverName);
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
            System.out.println(this.clientName + " 建立连接成功！");

            while ((line = in.readLine()) != null) {
                System.out.println("客户端[ " + clientName + " ]:" + line);

                CommandParsing.PARSING
                        .parsingText(line)
                        .parsingSucceed(command -> {

                        })
                        .serverInit(command -> {
                            int port = getAvailablePort();

                            out.println(port);
                            command.getCommandContext().addParam("name", serverName);
                            command.getCommandContext().addParam("port", port);
                        })
                        .commandTypeInit(FileCommand.class, command -> {
                            command.getCommandContext().addParam("filePath", "E:\\wudu\\Documents\\java\\OKHttp\\static\\server");
                            //command.getCommandContext().addParam("filePath", System.getProperty("user.dir"));
                        })
                        .execute(Command.SERVER_MODE)
                        .capture(CommandRuntimeException.class, e -> System.out.println(e.getMessage()));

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

    /**
     * 获取一个可用的端口
     * @return 可用端口 如果发生错误，返回-1
     */
    public static int getAvailablePort() {
        try (ServerSocket serverSocket = new ServerSocket(0)) {
            // 创建一个ServerSocket实例，并尝试绑定到0端口，这将让操作系统选择一个可用的端口
            // 获取选定的端口
            return serverSocket.getLocalPort();
        } catch (IOException ignored) {}
        // 关闭ServerSocket
        return -1; // 如果发生错误，返回-1
    }
}
