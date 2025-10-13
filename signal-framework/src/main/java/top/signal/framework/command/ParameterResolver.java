package top.signal.framework.command;

import java.util.*;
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

    /**
     * 解析整个命令步骤列表
     * @param steps 命令列表
     * @param params 参数
     * @return 返回解析好的命令列表
     */
    public static List<String> resolveSteps(List<String> steps, Map<String, Object> params){
        if (steps == null || steps.isEmpty())
            return Collections.emptyList();
        List<String> resolved = new ArrayList<>();
        for (String step : steps)
            resolved.add(resolveString(step,params));
        return resolved;
    }

    /**
     * 递归解析
     * 用于当参数本身含有嵌套变量时：
     * env: prod
     * path: "/opt/${env}"
     */
    public static Map<String, Object> resolveParams(Map<String, Object> params) {
        Map<String, Object> resolved = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : params.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof String str) {
                resolved.put(entry.getKey(), resolveString(str, params));
            } else {
                resolved.put(entry.getKey(), value);
            }
        }
        return resolved;
    }
}
