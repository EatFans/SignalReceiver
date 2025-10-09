package top.signal;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import top.signal.common.system.SystemInitializer;

/**
 * 命令接收器初始化
 *
 * @author Fan
 */
public class SignalReceiverInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {


    @Override
    public void initialize(ConfigurableApplicationContext applicationContext) {
        System.out.println("初始化中");

        SystemInitializer.checkSystemOperatingEnvironment();

    }
}
