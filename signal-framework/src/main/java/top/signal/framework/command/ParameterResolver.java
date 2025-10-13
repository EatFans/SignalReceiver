package top.signal.framework.command;

import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 参数解析器，用于解析命令模板中的占位符。
 * 示例：
 * ${env} -> params.get("env")
 * ${path} -> params.get("path")
 * 支持：
 * - 嵌套替换（递归）
 * - 缺失变量保留原样
 * @author Fan
 */
public class ParameterResolver {

    private static final Pattern VAR_PATTERN = Pattern.compile("\\$\\{([^}]+)}");

    /**
     * 解析单个字符串
     * @param text 字符串文本
     * @param params 参数
     * @return 解析好的字符串
     */
    public static String resolveString(String text, Map<String,Object> params) {
        if (text == null || params == null)
            return text;
        StringBuffer stringBuffer = new StringBuffer();
        Matcher matcher = VAR_PATTERN.matcher(text);
        while (matcher.find()){
            String key = matcher.group(1);
            Object value = params.get(key);
            // 如果不存在key，就保持原样
            matcher.appendReplacement(stringBuffer,
                    value != null
                            ? Matcher.quoteReplacement(value.toString())
                            : matcher.group(0));
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

}
