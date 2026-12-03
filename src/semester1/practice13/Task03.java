package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task03 {
    public static void run(){
        HashMap<String, String> settings = new HashMap<>(Map.of("theme" , "dark","lang" ,"uk"));
        System.out.println(settings.putIfAbsent("theme", "light"));
        System.out.println(settings.putIfAbsent("fontSize", "14"));
        System.out.println(settings);
        settings.replace("lang", "en");
        settings.replace("missingKey", "123");
        System.out.println(settings);
    }
}
