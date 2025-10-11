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

}

