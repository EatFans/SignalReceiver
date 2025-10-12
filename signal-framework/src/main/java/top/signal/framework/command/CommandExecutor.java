package top.signal.framework.command;


import top.signal.common.model.Command;

/**
 * 命令执行器接口
 *
 * @author Fan
 */
public interface CommandExecutor {
    /**
     * 当命令执行时候
     * @param command 命令
     *
     * @return 执行成功就返回true，否则将返回false
     */
    public String onCommand(Command command);
}
