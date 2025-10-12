package top.signal.framework.system;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ApplicationListener;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;
import top.signal.common.config.AppConfig;
import top.signal.common.config.CliConfig;
import top.signal.common.model.Command;
import top.signal.framework.yaml.YamlConfiguration;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 命令接收器配置文件加载器
 *
 * @author Fan
 */
@Component
@Slf4j
public class SignalConfigLoader implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    private final YamlConfiguration signalConfigFileYamlConfig = new YamlConfiguration();

    @Override
    public void initialize(ConfigurableApplicationContext context) {
        String configPath = context.getEnvironment().getProperty("app.config.path");
        if (configPath == null || configPath.isBlank()) {
            throw new IllegalStateException("未提供配置文件路径(--config)");
        }
        System.out.println(configPath + " fdshkfdshfksdh");

        signalConfigFileYamlConfig.load(new File(configPath));

        Object obj = signalConfigFileYamlConfig.get("commands");
        // 检查commands节点中数据是否为Map类型
        if (!(obj instanceof Map<?,?> map))
            throw new IllegalStateException("Commands in YAML Nodes are not objects");

        List<Command> commandList = new ArrayList<>();
        // 加载配置文件中的节点数据
        for (Map.Entry<?,?> entry : map.entrySet()){
            // 命令名字
            String name = String.valueOf(entry.getKey());
            Object val = entry.getValue();
            if (!(val instanceof Map<?,?> conf))
                continue;

            // 命令的介绍
            Object descObj = conf.get("description");
            String description = descObj == null ? "" : String.valueOf(descObj);

            // 参数列表
            List<String> params = new ArrayList<>();
            Object p = conf.get("params");
            if (p instanceof List<?> lp)
                for (Object o : lp)
                    params.add(String.valueOf(o));

            // 命令执行步骤命令
            List<String> steps = new ArrayList<>();
            Object s = conf.get("steps");
            if (s instanceof List<?> ls)
                for (Object o : ls)
                    steps.add(String.valueOf(o));

            Command command = new Command()
                    .name(name)
                    .description(description)
                    .params(params)
                    .steps(steps);
            commandList.add(command);

        }

        AppConfig appConfig = new AppConfig().commands(commandList);
        context.getBeanFactory().registerSingleton("appConfig",appConfig);

    }
}
