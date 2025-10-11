package top.signal.framework.command;


/**
 * 命令执行器接口
 *
 * @author Fan
 */
public interface CommandExecutor {
    /**
     * 当命令执行时候
     * @param command 主命令
     * @param args  参数
     *
     * @return 执行成功就返回true，否则将返回false
     */
    public boolean onCommand(String command, String[] args);
}
