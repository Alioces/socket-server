package org.example.command;

import java.util.Arrays;

public class CommandParsing {

    // 单列模式
    public static final CommandParsing PARSING = new CommandParsing();

    // 在命令解析成功时执行
    @FunctionalInterface
    public interface Succeed{
        void runOnSucceed(Command command);
    }

    // 在命令解析失败时执行
    @FunctionalInterface
    public interface Fail{
        void runOnFailure(String text);
    }

    // 私有构造函数
    private CommandParsing(){

    }

    /**
     * 解析使用空格分隔的文本，将其作为命令文本进行解析并构建调用
     * @param text 未解析的指令文本
     * @param succeed 解析成功时的回调
     * @param fail 解析失败时的回调
     */
    public void parsingText(String text, Succeed succeed, Fail fail) {
        // 将文本按空格分割成字符串数组
        String[] strings = text.split(" ");

        // 获取命令名称，并将其转换为小写
        String commandName = strings[0].toLowerCase();
        // 获取命令参数
        String[] commandArgs = Arrays.copyOfRange(strings ,1,strings.length);
        // 创建命令对象
        Command command;
        // 如果命令名称在已注册的命令名称列表中，则创建命令对象
        if (CommandFactory.FACTORY.getAllRegisteredCommandNames().contains(commandName)){
            command = CommandFactory.FACTORY.create(commandName, commandArgs);
            // 执行命令
            succeed.runOnSucceed(command);
        }
        // 如果命令执行失败，则执行失败处理函数
        if (fail != null){
            fail.runOnFailure(text);
        }
    }

    /**
     * 解析使用空格分隔的文本，将其作为命令文本进行解析并构建调用
     * @param text 未解析的指令文本
     * @param succeed 解析成功时的回调
     */
    public void parsingText(String text, Succeed succeed) {
        parsingText(text,succeed,null);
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

