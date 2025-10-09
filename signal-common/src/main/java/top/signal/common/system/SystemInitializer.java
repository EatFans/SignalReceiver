package top.signal.common.system;

import lombok.extern.slf4j.Slf4j;

import java.io.File;

/**
 * 系统初始化检查类
 *
 * @author Fan
 */
@Slf4j
public class SystemInitializer {

    /**
     * 系统运行环境检查
     */
    public static void checkSystemOperatingEnvironment(){
        // 检查配置文件

        // 检查日志文件

        // 检查文件目录

        // 检查数据
    }

    /**
     * 检查文件是否存在
     * @param path 文件路径
     * @param name 文件名字
     */
    private void checkFileExists(String path, String name) {
        File file = new File(path);
        if (!file.exists() || !file.isFile()) {
            log.error("{}不存在: {}", name, path);
            throw new RuntimeException(name + " 不存在: " + path);
        } else {
            log.info("{}已找到: {}", name, path);
        }
    }
}
