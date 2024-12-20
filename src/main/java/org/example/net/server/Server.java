package org.example.net.server;

import org.example.net.client.Client;

import java.io.IOException;
import java.net.ServerSocket;

public class Server implements Runnable{

    private int port = 81;

    private final String name;

    public Server() {
        this.name = "server";
    }

    public Server(int port,String name) {
        this.port = port;
        this.name = name;
    }

    /**
     * 当使用实现接口 {@code Runnable} 的对象时
     * 创建线程时，启动线程会导致对象的
     * {@code run} 方法，在单独执行
     * 线程。
     * <p>
     * 方法 {@code run} 的一般约定是它可以
     * 采取任何行动。
     *
     * @see Thread#run()
     */
    @Override
    public void run() {
        try {
            ServerSocket server = new ServerSocket(this.port);
            System.out.println("创建成功！开始监听");
            while (true){
                Thread client = new Thread(new Client(server.accept(), name));

                client.start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
