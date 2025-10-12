package top.signal.framework.command;

import top.signal.common.model.Command;

/**
 * 软件自带配置文件中命令执行器
 */
public class DefaultCommandExecutor implements CommandExecutor {

    @Override
    public String onCommand(Command command) {
        return "Hello World";
    }
}
