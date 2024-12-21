package org.example.command.implement;

import org.example.annotation.CommandName;
import org.example.command.ClientCommand;
import org.example.command.Command;

@CommandName(name = "help")
public class HelpCommand extends Command implements ClientCommand {

    /**
     * 执行命令操作
     */
    @Override
    public void execute() {
        System.out.println("帮助命令使用！");
    }
}
