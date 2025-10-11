package top.signal.common.config;

import lombok.Data;
import top.signal.common.model.Command;

import java.util.Map;

/**
 * app配置文件
 */
@Data
public class AppConfig {
    private Map<String, Command> commands;
}
