package semester1.practice13;

import java.util.HashMap;
import java.util.Objects;

public class Task21 {
    public static void run(){
        ConfigManager manager = new ConfigManager();
        manager.setParam("lol","lul");
        manager.setParam("six", "seven");
        manager.getParam("lol", "lul");
        System.out.println( manager.getAllParamsCopy());
        HashMap<String, String> copy =new HashMap<>(manager.getAllParamsCopy());
        copy.clear();
        System.out.println(copy);

    }
}
class ConfigManager{
    private HashMap<String, String> params = new HashMap<>();
    public void setParam(String key, String value){
        if( key==null || key.isEmpty()) return;
        params.put(key, value);
    }
    public String getParam(String key, String defaultValue){
        return params.getOrDefault(key, defaultValue);
    }
    public HashMap<String , String> getAllParamsCopy(){
        return new HashMap<>(params);
    }
}
