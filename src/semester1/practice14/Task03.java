package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task03 {
    public static void run(){
        Map<String, String> accessMap = new LinkedHashMap<>(16, 0.75f, true);
        accessMap.put("home","1");
        accessMap.put("catalog", "2");
        accessMap.put("cart", "3");
        accessMap.put("profile", "4");
        System.out.println(accessMap.keySet());
        System.out.println(accessMap.get("home"));
        System.out.println(accessMap.get("catalog"));
        System.out.println(accessMap.keySet());

    }
}
