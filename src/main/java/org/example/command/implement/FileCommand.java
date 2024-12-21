package org.example.command.implement;

import org.example.annotation.CommandName;
import org.example.command.ServerCommand;
import org.example.command.ClientCommand;
import org.example.command.Command;

import java.io.*;
import java.net.Socket;
import java.util.Arrays;
import java.util.Scanner;

@CommandName(name = "file")
public class FileCommand extends Command implements ServerCommand, ClientCommand {

    /**
     * 当在客户端环境下执行
     */
    @Override
    public void doClient() {
        switch (getArgs()[0].toLowerCase()){
            case "test"->{
                Socket socket = (Socket) getCommandContext().getParam("socket");
                System.out.println(socket);

            }
            default -> {
                System.out.println("没有选项！");
            }
        }
    }

    /**
     * 当在服务器环境下执行
     */
    @Override
    public void doServer() {
        switch (getArgs()[0].toLowerCase()){
            case "test"->{
                System.out.println(getCommandContext().getParam("socket"));
                Socket socket = (Socket) getCommandContext().getParam("socket");

            }
            default -> {
                System.out.println("没有选项！");
            }
        }
    }
}
