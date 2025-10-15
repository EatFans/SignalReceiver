package top.signal.framework.command;

import top.signal.common.model.Command;

import java.util.List;
import java.util.Map;

/**
 * 软件自带配置文件中命令执行器
 *
 * @author Fan
 */
public class DefaultCommandExecutor implements CommandExecutor {

    @Override
    public String onCommand(Command command) {
        String name = command.getName();
        Map<String, Object> params = command.getParams();
        List<String> steps = command.getSteps();

        // 将参数解析到命令中
        List<String> resolvedSteps = ParameterResolver.resolveSteps(steps, params);
        // TODO: 执行命令



        return "Hello World";
    }
}
