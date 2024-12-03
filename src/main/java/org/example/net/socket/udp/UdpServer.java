package org.example.net.socket.udp;

import java.io.IOException;
import java.net.DatagramSocket;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.SocketException;

public class UdpServer {
    public static void main(String[] args) throws IOException {
        DatagramSocket dataSocket = new DatagramSocket(7777);
        byte[] data = new byte[1024];
        System.out.println("建立成功！ 等待链接");
        while (true){
            DatagramPacket receivePacket = new DatagramPacket(data, data.length);
            dataSocket.receive(receivePacket);
            String message = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("收到: " + message);

            InetAddress IPAddress = receivePacket.getAddress();
            int port = receivePacket.getPort();
            byte[] sendData = message.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, IPAddress, port);
            dataSocket.send(sendPacket);
        }
    }
}
