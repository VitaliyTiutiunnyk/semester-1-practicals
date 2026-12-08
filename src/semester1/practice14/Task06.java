package semester1.practice14;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class Task06 {
    public static void run(){
        TreeMap<Integer, String> map = new TreeMap<>(Collections.reverseOrder());
        map.put(1500, "Player1");
        map.put(870, "Player2");
        map.put(1200, "Player3");
        map.put(760, "Player4");
        map.put(2000, "Player5");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(STR."\{entry.getValue()} — \{entry.getKey()} балів");
        }
        System.out.println(map.subMap(2000, true, 1500, true));
        TreeMap<String, Integer> map2 = new TreeMap<>(Comparator.comparingInt(String::length).
                thenComparing(Comparator.naturalOrder()));
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            map2.put(entry.getValue(), entry.getKey());
        }
        System.out.println(map);
        System.out.println(map2);
    }
}
