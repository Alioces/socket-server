package org.example.command.implement;

import org.example.annotation.CommandName;
import org.example.command.ServerCommand;
import org.example.command.ClientCommand;
import org.example.command.Command;
import org.example.net.Context;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;

@CommandName(name = "file")
public class FileCommand extends Command implements ServerCommand, ClientCommand {

    public FileCommand(){
        getCommandContext().addParam("serverFilePath", null);
        getCommandContext().addParam("clientFilePath", null);
    }

    /**
     * 当在客户端环境下执行
     */
    @Override
    public void doClient() {
        final String ip = (String) getCommandContext().getParam("ip");
        final int port = (Integer) getCommandContext().getParam("port");

        if (
                getCommandContext().getParam("serverFilePath") == null ||
                getCommandContext().getParam("clientFilePath") == null
        ){
            Client.clientRun(getCommandContext(),(context, out, in) -> {
                getCommandContext().addParam("serverFilePath", in.readLine());
                getCommandContext().addParam("clientFilePath", getCommandContext().getParam("filePath"));
                out.println(getCommandContext().getParam("clientFilePath"));
            });
        }

        if (getArgs().length < 1){
            System.out.println("文件命令 没有选项！");
            return;
        }

        switch (getArgs()[0].toLowerCase()){
            case "help" ->{
                System.out.println("file 指令所有选项:");
                String[] options = new String[]{
                       "test",
                        "s-path",
                        "s-url",
                        "s-list",
                        "c-path",
                        "c-list",
                        "download",
                        "upload"
                };

                for(String s : options){
                    System.out.println(s);
                }
            }

            case "test"->{
                Client.clientRun(getCommandContext(),Client::test);

                System.out.println("服务器 当前文件路径: " + getCommandContext().getParam("serverFilePath"));
                System.out.println("客户端 当前文件路径: " + getCommandContext().getParam("clientFilePath"));
            }

            case "s-path" -> System.out.println("服务器 当前文件路径: " + getCommandContext().getParam("serverFilePath"));
            case "s-list" -> Client.clientRun(getCommandContext(),(context, out, in) -> {
                String serverFilePath;
                while ((serverFilePath = in.readLine()) != null){
                    System.out.println(serverFilePath);
                }
            });
            case "s-url"-> System.out.println("连接的目标服务器 URL 信息 "+ getCommandContext().getParam("ip") + ":" + getCommandContext().getParam("port"));
            case "c-path" -> System.out.println("客户端 当前文件路径: " + getCommandContext().getParam("clientFilePath"));
            case "c-list" ->{
                File file = new File((String) getCommandContext().getParam("clientFilePath"));
                FileUtil.scanDirectory(new PrintWriter(System.out), file);
            }
            case "download" ->{
                String serverFilePath = (String) getCommandContext().getParam("serverFilePath");
                String clientFilePath = (String) getCommandContext().getParam("clientFilePath");
                Map<String,File> fileMap = new TreeMap<>();

                if (getArgs().length == 2){
                    serverFilePath = getArgs()[1];
                }
                if (getArgs().length == 3 && new File(getArgs()[2]).isDirectory()){
                    clientFilePath = getArgs()[2];
                    System.out.println("保存地址 不是目录！");
                    break;
                }

                Client.clientRun(getCommandContext(),(context, out, in) -> {
                    String fileName;
                    while ((fileName = in.readLine()) != null){
                        String[] arrs = fileName.split(" ");
                        fileMap.put(fileName,new File(arrs[0]));
                    }
                });

                fileMap.forEach((s, file) -> System.out.println(file.getAbsolutePath()));
                System.out.println("开始传输！");

                final String clientPath = clientFilePath;
                clientDownload(fileMap, clientPath, ip, port);
            }
            case "upload" ->{

            }
            default -> System.out.println("没有这个选项！");
        }
    }

    private void clientDownload(Map<String, File> fileMap, String clientPath, String ip, int port) {
        fileMap.forEach((type, file) -> {
            File targetFile = new File(clientPath + "\\" + file.getName());
            if (type.split(" ")[1].equals("d")){
                targetFile.mkdir();
                return;
            }

            new Thread(()->{
                try (Socket socket = new Socket(ip, port);
                     BufferedInputStream in = new BufferedInputStream(socket.getInputStream());
                     FileOutputStream out = new FileOutputStream(targetFile)
                ) {
                    byte[] buffer = new byte[1024];
                    // 定义一个变量，用于存储每次读取的字节数
                    int bytesRead;
                    // 循环读取文件内容，直到文件末尾
                    while ((bytesRead = in.read(buffer)) != -1) {
                        // 将读取的内容写入输出流
                        out.write(buffer,0, bytesRead);
                        // 刷新输出流，确保数据被写入
                        out.flush();
                    }
                    System.out.println(targetFile + " 完成！");
                } catch (IOException e) {
                    System.out.println(targetFile.getAbsolutePath() + " 发生读写错误！");
                }
            }).start();
        });
    }

    /**
     * 当在服务器环境下执行
     */
    @Override
    public void doServer() {
        final int port = (int) getCommandContext().getParam("port");

        if (
                getCommandContext().getParam("serverFilePath") == null ||
                getCommandContext().getParam("clientFilePath") == null
        ){
            Server.serverRun(getCommandContext(),(context, out, in) -> {
                getCommandContext().addParam("serverFilePath", getCommandContext().getParam("filePath"));
                out.println(getCommandContext().getParam("serverFilePath"));
                getCommandContext().addParam("clientFilePath", in.readLine());
            });
        }

        if (getArgs().length < 1){
            System.out.println("文件命令 没有选项！");
            return;
        }

        switch (getArgs()[0].toLowerCase()){
            case "test" ->{
                Server.serverRun(getCommandContext(),Server::test);

                System.out.println("服务器 当前文件路径: " + getCommandContext().getParam("serverFilePath"));
                System.out.println("客户端 当前文件路径: " + getCommandContext().getParam("clientFilePath"));
            }
            case "s-list" -> Server.serverRun(getCommandContext(),(context, out, in) -> {
                File file = new File((String) context.getParam("serverFilePath"));
                FileUtil.scanDirectory(out, file);
            });
            case "download" ->{
                System.out.println("发现文件传输申请！开始检索！");
                String serverFilePath = (String) getCommandContext().getParam("serverFilePath");
                Set<String> paths = new TreeSet<>();

                if (getArgs().length == 2){
                    serverFilePath = getArgs()[1];
                }
                if (getArgs().length == 3 && new File(getArgs()[2]).isDirectory()){
                    break;
                }

                File file = new File(serverFilePath);
                Server.serverRun(getCommandContext(),(context, out, in) -> {
                    FileUtil.scanDirectory(paths, file);
                    paths.forEach(out::println);
                });

                paths.forEach(System.out::println);
                System.out.println("开始传输！");

                serverDownload(paths);
            }
            case "upload" ->{
                System.out.println("发现文件传输申请！开始检索！");
                String serverFilePath = (String) getCommandContext().getParam("serverFilePath");
                Set<String> paths = new TreeSet<>();

                if (getArgs().length == 2){
                    serverFilePath = getArgs()[1];
                }
                if (getArgs().length == 3 && new File(getArgs()[2]).isDirectory()){
                    break;
                }
            }
            default -> System.out.println("没有这个选项！");
        }
    }

    private void serverDownload(Set<String> paths) {
        try (ServerSocket fileServerSocket = new ServerSocket((Integer) getCommandContext().getParam("port"))) {
            for (String path : paths) {
                String[] arrs = path.split(" ");
                if (arrs[1].equals("d")){
                    continue;
                }

                Socket socket = fileServerSocket.accept();
                new Thread(() -> {
                    File targetFile = new File(arrs[0]);
                    try(
                            BufferedInputStream fileIn = new BufferedInputStream(new FileInputStream(targetFile));
                            OutputStream out = socket.getOutputStream()
                    ) {
                        byte[] buffer = new byte[1024];
                        int bytesRead;
                        while ((bytesRead = fileIn.read(buffer)) != -1){
                            out.write(buffer, 0, bytesRead);
                            out.flush();
                        }
                        System.out.println(arrs[0] + " 完成！");
                    } catch (IOException e) {
                        System.out.println(arrs[0] + " 发生读写错误！");
                    }
                }).start();
            }
        } catch (IOException e) {
            System.out.println("建立传输时 发生错误");
        }
    }
}

@FunctionalInterface
interface NetSocket{
    void runNetIO(Context context ,PrintWriter out ,BufferedReader in) throws IOException;
}

class Server {
    public static void serverRun(Context context,NetSocket fun) {
        final int port = (int) context.getParam("port");
        try(ServerSocket server = new ServerSocket(port);
            Socket socket = server.accept();
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
            ) {
            fun.runNetIO(context,out,in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void test(Context context, PrintWriter out, BufferedReader in) throws IOException{
        System.out.println(in.readLine());
        System.out.println(context.getParam("name") + ": 收到收到!");
        out.println(context.getParam("name") + ": 收到收到!");
    }
}

class Client {
    public static void clientRun(Context context,NetSocket fun) {
        final String ip = (String) context.getParam("ip");
        final int port = (Integer) context.getParam("port");
        try (Socket socket = new Socket(ip, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
             ) {
            fun.runNetIO(context,out,in);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void test(Context context ,PrintWriter out ,BufferedReader in) throws IOException {
        out.println(context.getParam("name") + ": 发起测试 收到回复!!!");
        System.out.println(context.getParam("name") + ": 发起测试 收到回复!!!");
        System.out.println(in.readLine());
    }
}

class FileUtil{
    public static void scanDirectory(Writer out, File file){
        try {
            if (file.isFile()){
                out.write(file.getAbsolutePath() + "\n");
                out.flush();
            }else {
                File[] directory = file.listFiles();
                if (directory != null){
                    if (directory.length == 0){
                        out.write(file.getAbsolutePath() + "\\\n");
                        out.flush();
                    }
                    for(File file1 : directory){
                        scanDirectory(out, file1);
                    }
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void scanDirectory(Set<String> paths, File file){
        if (file.isFile()){
            paths.add(file.getAbsolutePath() + " f");
        }else {
            File[] directory = file.listFiles();
            if (directory != null){
                if (directory.length == 0){
                    paths.add(file.getAbsolutePath() + " d");
                }
                for(File file1 : directory){
                    scanDirectory(paths, file1);
                }
            }
        }
    }
}

