package org.example.command.util;


import lombok.Getter;
import lombok.Setter;
import org.example.net.Context;

/**
 *  操作命令抽象类
 */
@Setter
@Getter
public abstract class Command {

    /**
     * 服务器模式标识
     */
    public static final Integer SERVER_MODE = 1;

    /**
     * 客户端模式标识
     */
    public static final Integer CLIENT_MODE = 0;

    /**
     * 无类型端模式标识
     */
    public static final Integer NONE_MODE = -1;

    // 命令上下文
    private Context commandContext = new Context();

    // 命令参数
    private String[] args;

    // 执行命令
    public void execute(){}
}