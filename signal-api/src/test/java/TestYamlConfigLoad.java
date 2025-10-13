import top.signal.common.model.Command;
import top.signal.framework.yaml.YamlConfiguration;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * yaml配置文件加载测试
 */
public class TestYamlConfigLoad {
    public static void main(String[] args) {
        YamlConfiguration yamlConfiguration = new YamlConfiguration();
        yamlConfiguration.load(new File("/Users/fanzijian/WorkSpace/SignalReceiver/temp/signal-config.yaml"));

        Object obj = yamlConfiguration.get("commands");
        if (!(obj instanceof java.util.Map<?,?> map)) {
            throw new IllegalStateException("YAML 中的 commands 节点不是对象");
        }

        List<Command> commandList = new ArrayList<>();
        for (java.util.Map.Entry<?,?> entry : map.entrySet()) {
            String name = String.valueOf(entry.getKey());
            Object val = entry.getValue();
            if (!(val instanceof java.util.Map<?,?> conf)) continue;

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
            if (s instanceof List<?> ls) {
                for (Object o : ls) steps.add(String.valueOf(o));
            }

            Command cmd = new Command();
            cmd.setName(name);
            cmd.setDescription(description);
            cmd.setParams(params);
            cmd.setSteps(steps);
            commandList.add(cmd);
        }

        // 打印所有命令
        System.out.println("命令总数: " + commandList.size());
        for (Command c : commandList) {
            System.out.println(c);
            System.out.println(c.getDescription());
            System.out.println(c.getParams());
            System.out.println(c.getSteps());
        }

    }
}
