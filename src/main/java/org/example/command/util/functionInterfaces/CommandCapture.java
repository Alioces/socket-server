package org.example.command.util.functionInterfaces;

/**
 * 指令运行错误处理
 */
@FunctionalInterface
public interface CommandCapture{
    void capture(Exception e);
}