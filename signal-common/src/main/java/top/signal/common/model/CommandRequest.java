package top.signal.common.model;

import lombok.Data;

import java.util.List;

/**
 * 命令请求数据模型对象
 *
 * @author Fan
 */
@Data
public class CommandRequest {
    private String name;
    private List<String> args;
}
