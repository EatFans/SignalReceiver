package top.signal.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.signal.common.config.AppConfig;
import top.signal.common.model.ActionResult;
import top.signal.common.model.Command;
import top.signal.common.model.CommandRequest;
import top.signal.framework.command.CommandExecutor;
import top.signal.framework.command.CommandManager;


/**
 * 命令控制器类
 *
 * @author Fan
 */
@RestController
@RequestMapping("/command")
public class CommandController {

    @Autowired
    private CommandManager commandManager;

    @Autowired
    private AppConfig appConfig;

    /**
     * 命令执行
     * @param request 命令请求
     * @return 返回执行结果
     */
    @PostMapping("/exec")
    public ActionResult exec(@RequestBody CommandRequest request){
        // 检查命令是否注册
        if (!commandManager.isRegistered(request.getName()))
            return ActionResult.error("command not registered");

        // 执行命令
        Command command = commandManager.getCommand(request.getName());
        CommandExecutor executor = commandManager.getCommandExecutor(command);
        // 命令结果
        String result = executor.onCommand(command);

        return ActionResult.success("测试",appConfig.getCommands());
    }



}
