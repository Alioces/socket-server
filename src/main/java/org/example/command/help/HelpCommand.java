package org.example.command.help;

import org.example.annotation.CommandName;
import org.example.command.util.ClientCommand;
import org.example.command.util.Command;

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
