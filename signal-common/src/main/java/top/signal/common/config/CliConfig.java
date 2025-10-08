package top.signal.common.config;

import lombok.Data;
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
}
