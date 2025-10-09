package top.signal.cli;

import com.beust.jcommander.JCommander;
import com.beust.jcommander.Parameter;

/**
 * 启动参数解析
 *
 * @author Fan
 */
public class CliParser {

    @Parameter(names = {"--config", "-c"},description = "配置文件路径", required = true)
    private String configPath;

    @Parameter(names = {"--port", "-p"}, description = "服务端口")
    private int port = 8080;

    @Parameter(names = {"--log", "-l"}, description = "日志路径")
    private String logPath;

    private String springBanner = "off";

    public static CliParser parser(String[] args){
        CliParser parser = new CliParser();
        JCommander.newBuilder().addObject(parser).build().parse(args);
        return parser;
    }

    public String getConfigPath(){
        return configPath;
    }

    public int getPort() {
        return port;
    }

    public String getLogPath() {
        return logPath;
    }

    public String getSpringBanner(){
        return springBanner;
    }

}
