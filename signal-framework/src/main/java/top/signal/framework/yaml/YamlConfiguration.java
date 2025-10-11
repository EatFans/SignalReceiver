package top.signal.framework.yaml;

import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.SafeConstructor;

import java.io.*;
import java.util.*;

/**
 * 通用的 YAML 配置读取类
 * 类似 Bukkit 的 YamlConfiguration，支持多层 key 访问
 *
 * 示例：
 *   config.getString("database.host")
 *   config.getInt("server.port")
 *   config.getStringList("commands.deploy.steps")
 *
 * @author Fan
 */
public class YamlConfiguration {

    /** 保存YAML解析出来的数据 */
    private final Map<String, Object> data = new LinkedHashMap<>();

    /** SnakeYAML 实例 */
    private final Yaml yaml;

    public YamlConfiguration() {
        LoaderOptions options = new LoaderOptions();
        options.setAllowDuplicateKeys(false);
        this.yaml = new Yaml(new SafeConstructor(options));
    }

    /**
     * 从文件加载 YAML 数据
     */
    @SuppressWarnings("unchecked")
    public void load(File file) {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("YAML 文件不存在: " + file);
        }

        try (InputStream input = new FileInputStream(file)) {
            Object loaded = yaml.load(input);
            if (loaded instanceof Map<?, ?> map) {
                data.clear();
                data.putAll((Map<String, Object>) map);
            } else {
                throw new IllegalArgumentException("YAML 文件结构不合法: 根节点不是对象类型");
            }
        } catch (IOException e) {
            throw new RuntimeException("无法读取 YAML 文件: " + file, e);
        }
    }

    /**
     * 保存当前数据到 YAML 文件
     */
    public void save(File file) {
        try {
            if (!file.exists()) {
                File parent = file.getParentFile();
                if (parent != null) parent.mkdirs();
                file.createNewFile();
            }

            DumperOptions options = new DumperOptions();
            options.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            options.setIndent(2);
            options.setPrettyFlow(true);

            Yaml dumper = new Yaml(options);
            try (Writer writer = new FileWriter(file)) {
                dumper.dump(data, writer);
            }
        } catch (IOException e) {
            throw new RuntimeException("保存 YAML 文件失败: " + file, e);
        }
    }

    /**
     * 通用获取对象
     */
    public Object get(String key) {
        return getValueByPath(key);
    }

    /**
     * 获取字符串值
     */
    public String getString(String key) {
        Object value = getValueByPath(key);
        return value != null ? String.valueOf(value) : null;
    }

    /**
     * 获取字符串列表
     */
    @SuppressWarnings("unchecked")
    public String[] getStringList(String key) {
        Object value = getValueByPath(key);
        if (value instanceof List<?> list) {
            return list.stream().map(Object::toString).toArray(String[]::new);
        }
        return new String[0];
    }

    /**
     * 获取整数值
     */
    public int getInt(String key) {
        Object value = getValueByPath(key);
        if (value instanceof Number number) {
            return number.intValue();
        }
        try {
            return Integer.parseInt(String.valueOf(value));
        } catch (Exception e) {
            return 0;
        }
    }

    /**
     * 获取布尔值
     */
    public boolean getBoolean(String key) {
        Object value = getValueByPath(key);
        if (value instanceof Boolean bool) {
            return bool;
        }
        if (value != null) {
            return Boolean.parseBoolean(String.valueOf(value));
        }
        return false;
    }

    /**
     * 内部工具：根据路径获取值 (支持 "a.b.c" 形式的路径)
     */
    @SuppressWarnings("unchecked")
    private Object getValueByPath(String path) {
        String[] parts = path.split("\\.");
        Object current = data;

        for (String part : parts) {
            if (!(current instanceof Map)) return null;
            current = ((Map<String, Object>) current).get(part);
            if (current == null) return null;
        }
        return current;
    }
}