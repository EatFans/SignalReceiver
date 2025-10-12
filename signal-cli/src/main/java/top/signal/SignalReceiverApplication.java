package top.signal;

import org.pf4j.DefaultPluginManager;
import org.pf4j.PluginManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import top.signal.cli.CliParser;
import top.signal.common.config.CliConfig;
import top.signal.framework.system.SignalConfigLoader;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@SpringBootApplication
public class SignalReceiverApplication {
    public static void main(String[] args){
        CliParser cli = CliParser.parser(args);

        SpringApplication app = new SpringApplication(SignalReceiverApplication.class);
        app.setWebApplicationType(WebApplicationType.SERVLET);
        app.addInitializers(new SignalReceiverInitializer(
                new CliConfig()
                        .setPort(cli.getPort())
                        .setConfigPath(cli.getConfigPath())
                        .setLogPath(cli.getLogPath())
            )
        );
        app.addInitializers(new SignalConfigLoader());
        String logFile = Paths.get(cli.getLogPath(), LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")) + ".log").toString();
        app.setDefaultProperties(java.util.Map.of(
                "server.port", cli.getPort(),
                "app.config.path", cli.getConfigPath(),
                "logging.file.name", logFile,
                "spring.main.banner-mode", cli.getSpringBanner()
        ));
        ConfigurableApplicationContext context = app.run(args);
        CliConfig cliConfig = context.getBean(CliConfig.class);
        cliConfig.setPort(cli.getPort());
        cliConfig.setConfigPath(cli.getConfigPath());
        cliConfig.setLogPath(cli.getLogPath());

        // 插件加载
        PluginManager pluginManager = new DefaultPluginManager(Paths.get("plugin"));
        pluginManager.loadPlugins();
        pluginManager.startPlugins();
    }
}
