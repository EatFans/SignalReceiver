package top.signal.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 启动参数解析配置
 */
@Component
@Data
public class CliConfig {
    private int port;
    private String configPath;
    private String logPath;
    private String pluginFolderPath = "plugin";
    private String logFolderPath = "logs";

    public CliConfig(){}

    public CliConfig setPort(int port){
        this.port = port;
        return this;
    }

    public CliConfig setConfigPath(String configPath){
        this.configPath = configPath;
        return this;
    }

    public CliConfig setLogPath(String logPath){
        this.logPath = logPath;
        return this;
    }

}
