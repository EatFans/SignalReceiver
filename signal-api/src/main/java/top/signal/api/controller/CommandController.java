package top.signal.api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.signal.framework.command.CommandManager;

/**
 * 命令控制器类
 *
 * @author Fan
 */
@RestController
@RequestMapping("/command")
public class CommandController {

    private CommandManager commandManager;

    public CommandController(CommandManager commandManager){
        this.commandManager = commandManager;
    }

}
