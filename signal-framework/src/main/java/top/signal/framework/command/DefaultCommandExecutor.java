package top.signal.framework.command;

import lombok.extern.slf4j.Slf4j;
import top.signal.common.model.Command;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;

/**
 * 软件自带配置文件中命令执行器
 *
 * @author Fan
 */
@Slf4j
public class DefaultCommandExecutor implements CommandExecutor  {

    @Override
    public String onCommand(Command command) {
        StringBuilder result = new StringBuilder();

        Map<String, Object> params = command.getParams();
        List<String> steps = command.getSteps();

        // 参数解析
        List<String> resolvedSteps = ParameterResolver.resolveSteps(steps, params);

        try {
            for (String step : resolvedSteps) {
                Process process = Runtime.getRuntime().exec(step);
                process.waitFor();

                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(process.getInputStream()))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        result.append(line).append("\n");
                    }
                }
            }
        } catch (Exception e) {
            result.append("执行命令出错: ").append(e.getMessage());
            log.error(e.getMessage());
        }

        return result.toString();
    }
}
