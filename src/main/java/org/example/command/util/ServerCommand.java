package org.example.command.util;

/**
 * 标注服务端须同时执行指令接口
 */
public interface ServerCommand {
    /**
     * 当在服务器环境下执行
     */
    default void doServer(){};
}
