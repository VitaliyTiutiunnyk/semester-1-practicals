package semester1.practice14;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task18 {
    public static void run(){
        Map<String, String> students = new HashMap<>();
        students.put("Анна", "ІПЗ-11");
        students.put("Віталій", "ІПЗ-12");
        students.put("Настя", "ІПЗ-11");
        students.put("Макс", "ІПЗ-12");
        System.out.println(invertMap(students));
    }

    public static <K, V> Map<V, List<K>> invertMap(Map<K, V> source) {
        Map<V, List<K>> result = new HashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            result.computeIfAbsent(entry.getValue(), k -> new ArrayList<>()).add(entry.getKey());
        }
        return result;
    }
}
