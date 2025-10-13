package top.signal.common.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 命令数据模型对象类
 *
 * @author Fan
 */
@Data
public class Command {
    private String name;
    private String description;
    private Map<String,Object> params;
    private List<String> steps;

    public Command name(String name){
        this.name = name;
        return this;
    }

    public Command description(String description){
        this.description = description;
        return this;
    }

    public Command params(Map<String,Object> params){
        this.params = params;
        return this;
    }

    public Command steps(List<String> steps){
        this.steps = steps;
        return this;
    }
}
