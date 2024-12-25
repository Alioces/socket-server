package org.example.command;

/**
 * 解析完成后的命令运行器
 */
public class CommandRunner{

    // 在命令解析成功时执行
    @FunctionalInterface
    public interface Succeed{
        void runOnSucceed(Command command);
    }

    // 在命令解析失败时执行
    @FunctionalInterface
    public interface Fail{
        void runOnFailure();
    }

    // 指令参数初始化
    @FunctionalInterface
    public interface CommandInit{
        void Init(Command command);
    }

    private final Command tempCommand;

    public CommandRunner(Command tempCommand) {
        this.tempCommand = tempCommand;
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

            return this;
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
            return this;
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
            return this;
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
            return this;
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
    public void execute(int commandMode){
        if (tempCommand == null){
            return;
        }

        if (!(tempCommand instanceof ServerCommand)){
            commandMode = Command.NONE_MODE;
        }

        if (!(tempCommand instanceof ClientCommand)){
            commandMode = Command.NONE_MODE;
        }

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
    }

    /**
     * 按照无模式运行指令
     * 运行完成后 置空构建器中的指令
     */
    public void execute() {
        execute(Command.NONE_MODE);
    }
}