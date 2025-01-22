package org.example.command.util;

import java.util.Arrays;

public class CommandParsing {

    // 单列模式
    public static final CommandParsing PARSING = new CommandParsing();

    // 私有构造函数
    private CommandParsing() {
    }

    /**
     * 解析使用空格分隔的文本，将其作为命令文本进行解析并构建,提供给后续链式调用
     * @param text 未解析的指令文本
     * @return 返回一个包含指定构建的命令的运行器
     */
    public CommandRunner parsingText(String text) {
        // 将文本按空格分割成字符串数组
        String[] strings = text.split(" ");

        // 获取命令名称，并将其转换为小写
        String commandName = strings[0].toLowerCase();
        // 获取命令参数
        String[] commandArgs = Arrays.copyOfRange(strings ,1,strings.length);
        // 创建命令对象
        Command command = null;
        // 如果命令名称在已注册的命令名称列表中，则创建命令对象
        if (CommandFactory.FACTORY.getAllRegisteredCommandNames().contains(commandName)){
            command = CommandFactory.FACTORY.create(commandName, commandArgs);
        }

        // 返回一个包含指定构建的命令的新解析器
        return new CommandRunner(command);
    }

    /**
     * 判断是否是命令
     * @param text 未解析的指令文本
     */
    public boolean isCommand(String text){
        // 将文本按空格分割成字符串数组
        String[] strings = text.split(" ");
        // 获取命令名称，并将其转换为小写
        String commandName = strings[0].toLowerCase();
        // 如果命令名称在已注册的命令名称列表中，则创建命令对象
        return CommandFactory.FACTORY.getAllRegisteredCommandNames().contains(commandName);
    }
}

