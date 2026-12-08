package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task04 {
    public static void run(){
        LinkedHashMap<Integer, String> cache = new LinkedHashMap<Integer, String>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        cache.put(1, "Java");
        cache.put(2, "Python");
        cache.put(3, "C++");
        cache.get(1);
        cache.put(4, "C#");
        System.out.println(cache);
    }
}


