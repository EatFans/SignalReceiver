package top.signal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import top.signal.cli.CliParser;

@SpringBootApplication
public class SignalReceiverApplication {
    private static Logger logger = LoggerFactory.getLogger(SignalReceiverApplication.class);

    public static void main(String[] args){
        CliParser cli = CliParser.parser(args);

        SpringApplication app = new SpringApplication(SignalReceiverApplication.class);
        app.setWebApplicationType(WebApplicationType.SERVLET);
        app.setDefaultProperties(java.util.Map.of(
                "server.port", cli.getPort(),
                "app.config.path", cli.getConfigPath(),
                "spring.main.banner-mode", "off"
        ));
        logger.info("配置文件路径"+ cli.getConfigPath());
        logger.info("服务器端口"+cli.getPort());
        app.run(args);
    }
}
