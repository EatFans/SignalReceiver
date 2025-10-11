package top.signal.framework.system;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

/**
 * 系统启动后事件监听处理类
 *
 * @author Fan
 */
@Component
@Slf4j
public class SystemStartedEventListener implements ApplicationListener<ApplicationStartedEvent> {

    /**
     * SpringBoot 启动后事件
     * @param event 应用启动后事件
     */
    @Override
    public void onApplicationEvent(ApplicationStartedEvent event) {
        log.info("SpringBoot启动事件");

        // 注册命令监听器
        // ls

    }
}
