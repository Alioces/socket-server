package org.example.net.command.implement;

import org.example.annotation.CommandClass;
import org.example.net.command.Command;

@CommandClass(name = "file")
public class FileCommand extends Command {

    /**
     * 执行命令操作
     */
    @Override
    public void execute() {
        System.out.println("文件命令使用！");
    }
}
