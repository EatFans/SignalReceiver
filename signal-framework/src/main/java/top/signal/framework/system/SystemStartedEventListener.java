package top.signal.framework.system;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import top.signal.common.config.AppConfig;
import top.signal.common.model.Command;
import top.signal.framework.command.CommandManager;
import top.signal.framework.command.DefaultCommandExecutor;

import java.util.List;

/**
 * 系统启动后事件监听处理类
 *
 * @author Fan
 */
@Component
@Slf4j
public class SystemStartedEventListener implements ApplicationListener<ApplicationStartedEvent> {

    @Autowired
    private AppConfig appConfig;

    @Autowired
    private CommandManager commandManager;

    /**
     * SpringBoot 启动后事件
     * @param event 应用启动后事件
     */
    @Override
    public void onApplicationEvent(ApplicationStartedEvent event) {
        // 注册命令监听器
        log.info("Start registering all command executors...");
        registerSystemCommands();

    }

    /**
     * 注册内置的全部配置文件中命令的监听器
     */
    private void registerSystemCommands(){
        List<Command> commands = appConfig.getCommands();
        for (Command command : commands){
            commandManager.register(command,new DefaultCommandExecutor());
        }
        log.info("Registered all command executors successfully.");
    }
}
