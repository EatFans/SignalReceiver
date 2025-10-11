package top.signal.common.model;

import lombok.Data;

import java.util.List;

/**
 * 命令数据模型对象类
 *
 * @author Fan
 */
@Data
public class Command {
    private String description;
    private List<String> params;
    private List<String> steps;
}
