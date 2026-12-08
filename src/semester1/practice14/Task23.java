package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BinaryOperator;

public class Task23 {
    public static void run(){
        Map<String, Integer> a = new LinkedHashMap<>();
        a.put("java", 3);
        a.put("map", 2);
        Map<String, Integer> b = new LinkedHashMap<>();
        b.put("java", 4);
        b.put("set", 1);
        System.out.println("Сума: " + mergeMaps(a, b, Integer::sum));
        Map<String, String> first = new LinkedHashMap<>();
        first.put("a", "перше");
        Map<String, String> second = new LinkedHashMap<>();
        second.put("a", "друге");
        second.put("b", "нове");
        System.out.println("Рядки: " + mergeMaps(first, second, (v1, v2) -> v1 + ", " + v2));
    }

    public static <K, V> Map<K, V> mergeMaps(Map<K, V> first, Map<K, V> second,
                                             BinaryOperator<V> resolver) {
        Map<K, V> result = new LinkedHashMap<>(first);
        for (Map.Entry<K, V> entry : second.entrySet()) {
            result.merge(entry.getKey(), entry.getValue(), resolver);
        }
        return result;
    }
}
