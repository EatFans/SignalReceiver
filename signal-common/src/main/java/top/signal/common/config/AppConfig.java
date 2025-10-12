package top.signal.common.config;

import lombok.Data;
import org.springframework.stereotype.Component;
import top.signal.common.model.Command;

import java.util.List;

/**
 * app配置文件
 */
@Component
@Data
public class AppConfig {
    private List<Command> commands;

    public AppConfig commands(List<Command> commands){
        this.commands = commands;
        return this;
    }
}
