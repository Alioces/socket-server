package org.example.command.util.functionInterfaces;

import org.example.command.util.Command;

/**
 * 在命令解析成功时执行
 */
@FunctionalInterface
public interface Succeed{
    void runOnSucceed(Command command);
}