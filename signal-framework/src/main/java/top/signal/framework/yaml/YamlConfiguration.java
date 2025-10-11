package top.signal.framework.yaml;

import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.SafeConstructor;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

/**
 * yaml配置类
 *
 * @author Fan
 */
public class YamlConfiguration {

    private final Map<String,Object> data = new HashMap<>();
    private final Yaml yaml;

    public YamlConfiguration(){
        LoaderOptions options = new LoaderOptions();
        options.setAllowDuplicateKeys(false);
        this.yaml = new Yaml(new SafeConstructor(options));
    }

    /**
     * TODO
     * @param file
     */
    public void load(File file){

    }

    /**
     * TODO
     * @param key
     * @return 返回Object value
     */
    public Object get(String key){
        return null;
    }

    /**
     * TODO
     * @param key
     * @return 返回String value
     */
    public String getString(String key){
        return null;
    }

    /**
     * TODO
     * @param key
     * @return 返回StringList value
     */
    public String[] getStringList(String key){
        return null;
    }

    /**
     * TODO
     * @param key
     * @return 返回int value
     */
    public int getInt(String key){
        return 0;
    }

    /**
     * TODO
     * @param key
     * @return 返回boolean value
     */
    public boolean getBoolean(String key){
        return false;
    }

    /**
     * TODO
     * @param file
     */
    public void save(File file){

    }
}
