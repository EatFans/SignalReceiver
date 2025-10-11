package top.signal.framework.command;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * 命令管理类
 *
 * @author Fan
 */
@Component
@Slf4j
public class CommandManager {
    private final Map<String, CommandExecutor> commandExecutorMap = new HashMap<>();

    public CommandManager(){
        log.info("命令管理器已经初始化实例");
    }

    /**
     * 注册指令
     * @param commandName 指令名字
     * @param commandExecutor 指令执行器
     */
    public void register(String commandName, CommandExecutor commandExecutor){
        commandExecutorMap.put(commandName, commandExecutor);
        log.info("The command {} has been successfully registered", commandName);
    }

    /**
     * 获取命令执行器
     * @param name 名字
     * @return 获取结果
     */
    public CommandExecutor getCommandExecutor(String name){
        return commandExecutorMap.get(name);
    }

    /**
     * 是否注册
     * @param name 命令主名字
     * @return 如果注册了就返回true，否则就返回false
     */
    public boolean isRegistered(String name){
        return commandExecutorMap.containsKey(name);
    }

}

