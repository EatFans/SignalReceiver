package top.signal.common.util;

/**
 * 字符串相关静态工具类
 *
 * @author Fan
 */
public class StringUtils {

    /**
     * 检查字符串是否为空
     * @param str 字符串
     * @return 如果为空就返回true，否则就返回false
     */
    public static boolean isEmpty(String str){
        return str == null || str.isEmpty();
    }

    /**
     * 检查字符串是否为空
     * @param str 字符串
     */
    public static boolean isBlank(String str){
        return str.isBlank();
    }
}
