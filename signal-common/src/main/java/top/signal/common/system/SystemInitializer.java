package top.signal.common.system;

import lombok.extern.slf4j.Slf4j;
import top.signal.common.util.StringUtils;

import java.io.File;

/**
 * 系统初始化检查类
 *
 * @author Fan
 */
@Slf4j
public class SystemInitializer {


    /**
     * 在 Spring Boot 启动前进行检查，直接使用 CLI 解析的路径
     */
    public static void checkConfigPaths(String configPath){
        if (StringUtils.isEmpty(configPath) || StringUtils.isBlank(configPath)) {
            log.error("未提供配置文件路径(--config)");
            throw new IllegalStateException("未提供配置文件路径(--config)");
        }
        checkFileExists(configPath, "signal.yaml");
    }

    /**
     * 检查目录是否存在
     * @param folderPath 文件目录路径
     */
    public static void checkFolder(String folderPath){
        if (StringUtils.isEmpty(folderPath) || StringUtils.isBlank(folderPath)){
            log.error("{} 路径错误",folderPath);
            throw new IllegalStateException("plugin 路径错误");
        }
        checkFolderExists(folderPath);
    }


    /**
     * 检查文件是否存在
     * @param path 文件路径
     * @param name 文件名字
     */
    private static void checkFileExists(String path, String name) {
        File file = new File(path);
        if (!file.exists() || !file.isFile()) {
            log.error("{}不存在: {}", name, path);
            throw new RuntimeException(name + " 不存在: " + path);
        } else {
            log.info("{}已找到: {}", name, path);
        }
    }

    /**
     * 检查文件夹是否存在
     * @param path 文件路径
     */
    private static void checkFolderExists(String path) {
        File folder = new File(path);
        if (!folder.exists() || !folder.isDirectory()){
            boolean ok = folder.mkdirs();
            log.info("{} 不存在，已创建: {}", path, folder.getAbsolutePath());
            if (!ok)
                throw new IllegalStateException("目录创建失败: " + folder.getAbsolutePath());
            return;
        }
        log.info("{} 目录初始化完成，位置: {}", path, folder.getAbsolutePath());
    }
}
