package org.example.command.util;

/**
 * 标注客户端须同时执行指令接口
 */
public interface ClientCommand {
    /**
     * 当在客户端环境下执行
     */
    default void doClient(){};
}
