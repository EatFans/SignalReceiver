package top.signal.plugin;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ConfigurableApplicationContext;


/**
 * 插件初始化
 *
 * @author Fan
 */
public class PluginInitializer{

    private static Logger logger = LoggerFactory.getLogger(PluginInitializer.class);

    /**
     * 初始化
     * @param applicationContext app上下文
     */
    public static void initialize(ConfigurableApplicationContext applicationContext) {
        logger.info("插件开始初始化");
    }
}
