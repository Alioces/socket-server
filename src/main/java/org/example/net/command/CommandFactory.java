package org.example.net.command;

import org.example.annotation.CommandClass;
import org.example.net.command.implement.FileCommand;
import org.example.net.command.implement.HelpCommand;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * 命令工厂类
 */
public class CommandFactory {

    // 单例模式构建
    public static final CommandFactory FACTORY = new CommandFactory();

    // 创建一个Map，用于存储命令名称和命令实现类的对应关系
    private final Map<String, Class<? extends Command>> commandMap = new HashMap<>();

    // 私有构造函数，用于初始化注册表
    private CommandFactory(){
        // 注册命令实现类
        registerCommandClass(FileCommand.class);
        registerCommandClass(HelpCommand.class);
    }

    /**
     * 在注册表中注册命令实现类
     * @param commandClass 命令实现类
     */
    public void registerCommandClass(Class<? extends Command> commandClass){
        // 判断命令实现类是否被 @CommandClass 注解修饰
        if (commandClass.isAnnotationPresent(CommandClass.class)){
            // 将命令名称和命令实现类存入注册表
            commandMap.put(commandClass.getAnnotation(CommandClass.class).name() , commandClass);
        }
    }

    /**
     * 获取所有已经注册完成的命令名称
     * @return 包含所有注册命令名称的列表
     */
    public List<String> getAllRegisteredCommandNames(){
        // 返回注册表中的所有命令名称
        return this.commandMap.keySet().stream().toList();
    }

    /**
     * 在注册表中查找并根据 命令名称 创建命令对象
     * @param commandName 命令名称
     * @param args 命令参数
     * @return 可执行的命令对象
     */
    public Command create(String commandName , String[] args) {
        try {
            // 根据命令名称从注册表中获取命令实现类，并创建命令对象
            Command obj = commandMap.get(commandName).getDeclaredConstructor().newInstance();
            // 添加命令参数
            obj.setArgs(args);
            return obj;
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            e.printStackTrace();
        }
        return null;
    }
}