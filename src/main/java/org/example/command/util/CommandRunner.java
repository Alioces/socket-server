package org.example.command.util;

import org.example.command.util.functionInterfaces.CommandCapture;
import org.example.command.util.functionInterfaces.CommandInit;
import org.example.command.util.functionInterfaces.Fail;
import org.example.command.util.functionInterfaces.Succeed;

/**
 * 解析完成后的命令运行器
 */
public class CommandRunner{

    private final Command tempCommand;

    private final Exception commandException;

    public CommandRunner(Command tempCommand) {
        this.tempCommand = tempCommand;
        this.commandException = null;
    }

    private CommandRunner(Command tempCommand,Exception exception) {
        this.tempCommand = tempCommand;
        this.commandException = exception;
    }

    /**
     * 对命令解析结果进行相关回调操作
     * @param succeed 解析成功时的回调
     * @param fail 解析失败时的回调
     * @return 返回原解析器
     */
    public CommandRunner parsingAfter(Succeed succeed, Fail fail){
        if (tempCommand == null){
            if (fail != null){
                fail.runOnFailure();
            }

            return new CommandRunner(null,new NullPointerException("解析指令失败"));
        }

        if (succeed != null){
            succeed.runOnSucceed(tempCommand);
        }

        return this;
    }


     /**
     * 对命令解析成功结果进行相关回调操作
     * @param succeed 解析成功时的回调
     * @return 返回原解析器
     */
    public CommandRunner parsingSucceed(Succeed succeed){
        return parsingAfter(succeed,null);
    }

     /**
     * 对命令解析的失败结果进行相关回调操作
     * @param fail 解析失败成功时的回调
     * @return 返回原解析器
     */
    public CommandRunner parsingFail(Fail fail){
        return parsingAfter(null,fail);
    }

    /**
     * 对于支持服务器命令的初始化操作
     * @param server 初始化操作回调函数
     * @return 返回原解析器
     */
    public CommandRunner serverInit(CommandInit server){
        if (tempCommand == null){
            return new CommandRunner(null,new NullPointerException("解析指令失败"));
        }

        if (this.tempCommand instanceof ServerCommand){
            server.Init(this.tempCommand);
        }

        return this;
    }

    /**
     * 对于支持客户端命令的初始化操作
     * @param client 初始化操作回调函数
     * @return 返回原解析器
     */
    public CommandRunner clientInit(CommandInit client){
        if (tempCommand == null){
            return new CommandRunner(null,new NullPointerException("解析指令失败"));
        }

        if (this.tempCommand instanceof ClientCommand){
            client.Init(this.tempCommand);
        }

        return this;
    }

    /**
     * 对于特定类型命令的初始化操作
     * @param command 初始化操作回调函数
     * @return 返回原解析器
     */
    public CommandRunner commandTypeInit(Class<? extends Command> classType,CommandInit command){
        if (tempCommand == null){
            return new CommandRunner(null,new NullPointerException("解析指令失败"));
        }

        if (tempCommand.getClass().equals(classType)){
            command.Init(this.tempCommand);
        }

        return this;
    }


    /**
     * 根据指定的模式运行指令，如果指令不支持该模式则自动切换为 无模式运行
     * 运行完成后 置空构建器中的指令
     * @param commandMode 指令的运行模式
     */
    public CommandRunner execute(int commandMode){
        if (tempCommand == null){
            return new CommandRunner(null,new NullPointerException("解析指令失败"));
        }

        if (!(tempCommand instanceof ServerCommand)){
            commandMode = Command.NONE_MODE;
        }

        if (!(tempCommand instanceof ClientCommand)){
            commandMode = Command.NONE_MODE;
        }

        try {
            switch (commandMode){
                case 1 -> {
                    assert tempCommand instanceof ServerCommand;
                    ((ServerCommand) tempCommand).doServer();
                }
                case 0 -> {
                    assert tempCommand instanceof ClientCommand;
                    ((ClientCommand) tempCommand).doClient();
                }
                default -> this.tempCommand.execute();
            }
        }catch (Exception e){
            System.out.println("命令执行出现错误!");
            return new CommandRunner(tempCommand,e);
        }

        return this;
    }

    /**
     * 按照无模式运行指令
     * 运行完成后 置空构建器中的指令
     */
    public CommandRunner execute() {
        return execute(Command.NONE_MODE);
    }

    /**
     * 对链式操作进行错误捕获处理
     * @param exceptionType 要捕获的错误类型
     * @param capture 错误处理方法
     * @return 错误处理完成后的运行器
     */
    public CommandRunner capture(Class<? extends Exception> exceptionType, CommandCapture capture){
        // 如果commandException不为空，并且commandException的类型等于exceptionType
        if (this.commandException != null && this.commandException.getClass().equals(exceptionType)){
            // 调用capture的capture方法，传入commandException
            capture.capture(this.commandException);
        }

        // 返回一个新的CommandRunner对象，传入tempCommand
        return new CommandRunner(tempCommand);
    }

    /**
     * 对链式操作进行错误捕获处理
     * @param capture 错误处理方法
     * @return 错误处理完成后的运行器
     */
    public CommandRunner capture(CommandCapture capture){
        // 如果commandException不为空
        if (this.commandException != null){
            // 调用capture的capture方法，传入commandException
            capture.capture(this.commandException);
        }

        // 返回一个新的CommandRunner对象，传入tempCommand
        return new CommandRunner(tempCommand);
    }
}