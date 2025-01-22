package org.example.command.util.functionInterfaces;

import org.example.command.util.Command;

/**
 * 指令参数初始化
 */
@FunctionalInterface
public interface CommandInit{
    void Init(Command command);
}