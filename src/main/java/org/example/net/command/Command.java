package org.example.net.command;


import lombok.Getter;
import lombok.Setter;

/**
 *  操作命令抽象类
 */
@Setter
@Getter
public abstract class Command {

    // 命令参数
    private String[] args;

    // 执行命令
    public abstract void execute();
}