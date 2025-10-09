package top.signal;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import top.signal.common.config.CliConfig;
import top.signal.common.system.SystemInitializer;
import top.signal.common.util.StringUtils;

/**
 * 命令接收器初始化
 *
 * @author Fan
 */
public class SignalReceiverInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    private CliConfig cliConfig;

    /**
     * 初始化构造方法，传入CLI解析后的配置数据
     * @param cliConfig Cli解析后的配置数据
     */
    public SignalReceiverInitializer(CliConfig cliConfig){
        this.cliConfig = cliConfig;
    }

    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        System.out.println("初始化中");
        System.out.println(cliConfig.getPort());
        System.out.println(cliConfig.getConfigPath());
        System.out.println(cliConfig.getLogPath());

        // 检查配置文件是否存在
        SystemInitializer.checkConfigPaths(cliConfig.getConfigPath());

        // 检查根目录下plugin目录
        SystemInitializer.checkFolder(cliConfig.getPluginFolderPath());

        // 检查用户没有手动指定日志目录，否则就检查当前目录下是否有logs文件夹，如果没有就
        if (StringUtils.isEmpty(cliConfig.getLogPath())
                || StringUtils.isBlank(cliConfig.getLogPath())){
            // 如果为空，说明用户没有指定日志文件路径
            // 检查当前工作目录是否存在logs文件目录
            SystemInitializer.checkFolder(cliConfig.getLogFolderPath());
        }
    }
}
