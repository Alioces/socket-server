package org.example.command.util.functionInterfaces;

/**
 * 在命令解析失败时执行
 */
@FunctionalInterface
public interface Fail{
    void runOnFailure();
}