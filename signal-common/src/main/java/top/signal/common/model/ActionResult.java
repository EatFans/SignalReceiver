package top.signal.common.model;


import java.util.HashMap;

/**
 * 操作结果数据模型对象
 *
 * @author Fan
 */
public class ActionResult extends HashMap<String, Object> {

    private static final int SUCCESS_CODE = 200;

    private static final int ERROR_CODE = 500;

    private static final String CODE_LABEL = "code";

    private static final String DATA_LABEL = "data";

    private static final String MSG_LABEL = "msg";

    public ActionResult(int code, Object data, String msg){
        super.put(CODE_LABEL, code);
        super.put(DATA_LABEL,data);
        super.put(MSG_LABEL,msg);
    }

    public ActionResult(int code, String msg){
        super.put(CODE_LABEL, code);
        super.put(MSG_LABEL,msg);
    }

    public ActionResult(){}

    public static ActionResult success(String msg, Object data){
        return new ActionResult(SUCCESS_CODE,data,msg);
    }

    public static ActionResult success(String msg){
        return ActionResult.success(msg,null);
    }

    public static ActionResult success(){
        return ActionResult.success("Operation successful", null);
    }

    public static ActionResult error(String msg, Object data){
        return new ActionResult(ERROR_CODE,data,msg);
    }

    public static ActionResult error(String msg){
        return ActionResult.error(msg, null);
    }

    public static ActionResult error(){
        return ActionResult.error("Operation failed", null);
    }

    /**
     * 重写HashMap中的put方法
     * @param key key with which the specified value is to be associated
     * @param value value to be associated with the specified key
     * @return ActionResult
     */
    @Override
    public ActionResult put(String key, Object value) {
        super.put(key,value);
        return this;
    }
}
