package org.example.net.socket.tcp.httpServer.client;

import java.io.*;
import java.net.Socket;
import java.util.Arrays;


public class FileClient extends Client {

    private  File file;

    public FileClient(Socket socket) {
        super(socket);
    }

    @Override
    protected String getResponse() {
        // 获取请求路径
        String[] requestPath = request.getRequestLine().split(" ");
        // 获取文件路径
        String filePath = "static" + requestPath[1];
        System.out.println(Arrays.toString(requestPath));

        file = new File(filePath);
        // 如果请求路径为根目录，则调用父类方法
        if (!file.isFile() && requestPath[1].equals("/")){
            return super.getResponse();
        }

        // 如果请求路径不存在，则返回错误页面
        if (!file.isFile()){
            String errorFile = getTextFile("static/error.html");

            return "HTTP/1.1 200 OK\r\n" +
                "Content-Type: text/html; charset=UTF-8\r\n" +
                "Content-Length: " + errorFile.length() + "\r\n" +
                "\r\n" +
                errorFile;
        }

        // 如果请求路径为html文件，则返回html文件内容
        if (file.getName().split("\\.")[1].equals("html")){
            String htmlFile = getTextFile(file);

            return "HTTP/1.1 200 OK\r\n" +
                "Content-Type: text/html; charset=UTF-8\r\n" +
                "Content-Length: " + htmlFile.length() + "\r\n" +
                "\r\n" +
                htmlFile;
        }

        // 如果请求路径为其他文件，则返回文件内容
        return "HTTP/1.1 200 OK\r\n" +
                    "Content-Disposition: attachment; filename=" + file.getName() + "\r\n" +
                    "Content-Type: application/octet-stream\r\n" +
                    "\r\n";
    }

    @Override
    protected void outEnd(OutputStream out) {
        // 创建一个BufferedInputStream对象，用于读取文件
        try (BufferedInputStream fileInputStream = new BufferedInputStream(new FileInputStream(file))) {
            // 创建一个字节数组，用于存储读取的文件内容
            byte[] buffer = new byte[1024];
            // 定义一个变量，用于存储每次读取的字节数
            int bytesRead;
            // 循环读取文件内容，直到文件末尾
            while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                    // 将读取的内容写入输出流
                    out.write(buffer, 0, bytesRead);
                    // 刷新输出流，确保数据被写入
                    out.flush();
            }

        }catch (IOException e){
            // 如果读取文件时发生错误，打印错误信息
            System.out.println("读取文件时发生错误");
        }
    }

    @Override
    protected boolean isOutEnd() {
        // 判断是否到达输出结束
        return true;
    }

    private String getTextFile(String path){
        // 根据路径获取文本文件
        File file = new File(path);
        StringBuilder text = new StringBuilder();

        try (FileReader fileReader = new FileReader(file)) {
            // 创建字符数组，用于存储文件内容
            char[] fileLine = new char[1024];
            // 循环读取文件内容
            while (fileReader.read(fileLine) != -1){
                text.append(fileLine);
            }
        }catch (IOException e){
            // 异常处理
            e.printStackTrace();
            // 如果文件不存在，则返回一个默认的HTML页面
            text = new StringBuilder("""
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <title>没有文件</title>
                    </head>
                    <body>
                    <h1>服务器里根本就没有！</h1>
                    </body>
                    </html>
                    """);
        }

        return text.toString();
    }

     private String getTextFile(File file){

        StringBuilder text = new StringBuilder();

        try (FileReader fileReader = new FileReader(file)) {
            char[] fileLine = new char[1024];
            while (fileReader.read(fileLine) != -1){
                text.append(fileLine);
            }
        }catch (IOException e){
            e.printStackTrace();
            text = new StringBuilder("""
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <title>没有文件</title>
                    </head>
                    <body>
                    <h1>服务器里根本就没有！</h1>
                    </body>
                    </html>
                    """);
        }

        return text.toString();
    }
}
