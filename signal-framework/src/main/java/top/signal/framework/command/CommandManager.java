package top.signal.framework.command;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import top.signal.common.model.Command;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * 命令管理类
 *
 * @author Fan
 */
@Component
@Slf4j
public class CommandManager {
    private final Map<String, Command> commandNameMap = new HashMap<>();
    private final Map<Command, CommandExecutor> commandExecutorMap = new HashMap<>();

    public CommandManager(){
        log.info("命令管理器已经初始化实例");
    }


    /**
     * 注册指令
     * @param command 命令
     * @param commandExecutor 命令执行器
     */
    public void register(Command command, CommandExecutor commandExecutor){
        commandNameMap.put(command.getName(),command);
        commandExecutorMap.put(command,commandExecutor);
        log.info("The command {} has been successfully registered", command.getName());
    }

    /**
     * 获取命令执行器
     * @param command 命令
     * @return 获取结果
     */
    public CommandExecutor getCommandExecutor(Command command){
        return commandExecutorMap.get(command);
    }

    /**
     * 获取命令
     * @param name 命令名字
     * @return 获取结果
     */
    public Command getCommand(String name){
        return commandNameMap.get(name);
    }

    /**
     * 是否注册
     * @param name 命令主名字
     * @return 如果注册了就返回true，否则就返回false
     */
    public boolean isRegistered(String name) {
        return commandNameMap.containsKey(name) &&
                commandExecutorMap.keySet().stream()
                        .filter(Objects::nonNull)
                        .anyMatch(command -> command.getName().equals(name));
    }

}

