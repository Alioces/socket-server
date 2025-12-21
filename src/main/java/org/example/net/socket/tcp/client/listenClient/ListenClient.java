package org.example.net.socket.tcp.client.listenClient;

import lombok.Getter;
import lombok.Setter;
import org.example.net.socket.SocketClient;
import org.example.net.socket.SocketDelegationClient;
import org.example.net.socket.SocketRequest;

import java.net.Socket;

/**
 * ListenClient类是一个抽象类，实现了SocketDelegationClient接口。
 * 该类主要负责客户端的监听功能，并封装了客户端套接字和请求处理的相关属性和方法。
 */
public abstract class ListenClient implements SocketDelegationClient {
    // 客户端套接字，用于与服务器进行通信
    protected final SocketClient socketClient;
    // 网络套接字，表示客户端的网络连接
    protected final Socket clientSocket;

    @Getter
    @Setter
    // SocketRequest对象，用于封装客户端的请求信息
    protected SocketRequest socketRequest;

    /**
     * ListenClient的构造函数，用于初始化客户端套接字和网络套接字
     * @param clientSocket 客户端的网络套接字
     * @param socketClient 客户端套接字对象，用于处理具体的通信逻辑
     */
    protected ListenClient(Socket clientSocket, SocketClient socketClient) {
        this.socketClient = socketClient;
        this.clientSocket = clientSocket;
        this.socketRequest = new SocketRequest() {};
    }
}
