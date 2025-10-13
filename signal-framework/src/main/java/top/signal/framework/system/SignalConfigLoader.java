package top.signal.framework.system;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import top.signal.common.config.AppConfig;
import top.signal.common.model.Command;
import top.signal.framework.yaml.YamlConfiguration;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Configuration
@Slf4j
public class SignalConfigLoader {

    @Autowired
    private Environment env;

    private final YamlConfiguration signalConfigFileYamlConfig = new YamlConfiguration();

    @Bean
    public AppConfig appConfig() {
        String configPath = env.getProperty("app.config.path");
        if (configPath == null || configPath.isBlank()) {
            throw new IllegalStateException("未提供配置文件路径(--config)");
        }

        signalConfigFileYamlConfig.load(new File(configPath));

        Object obj = signalConfigFileYamlConfig.get("commands");
        if (!(obj instanceof Map<?,?> map))
            throw new IllegalStateException("Commands in YAML Nodes are not objects");

        List<Command> commandList = new ArrayList<>();
        for (Map.Entry<?,?> entry : map.entrySet()){
            String name = String.valueOf(entry.getKey());
            Object val = entry.getValue();
            if (!(val instanceof Map<?,?> conf)) continue;

            Object descObj = conf.get("description");
            String description = descObj == null ? "" : String.valueOf(descObj);

            Map<String, Object> params = new LinkedHashMap<>();
            Object p = conf.get("params");
            if (p instanceof Map<?, ?> pm) {
                for (Map.Entry<?, ?> e : pm.entrySet()) {
                    params.put(String.valueOf(e.getKey()), e.getValue());
                }
            }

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

        return new AppConfig().commands(commandList);
    }
}
