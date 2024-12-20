package org.example.net.command.implement;

import org.example.annotation.CommandClass;
import org.example.net.command.Command;

@CommandClass(name = "help")
public class HelpCommand extends Command {

    /**
     * 执行命令操作
     */
    @Override
    public void execute() {
        System.out.println("帮助命令使用！");
    }
}
