package semester1.practice14;

import java.time.DayOfWeek;
import java.util.HashMap;
import java.util.Map;

public class Task22 {
    public static void run(){
        Map<String, Integer> a = new HashMap<>();
        a.put("Анна", 90);
        Map<Integer, Double> b = new HashMap<>();
        b.put(1, 12.5);
        Map<DayOfWeek, Long> c = new HashMap<>();
        c.put(DayOfWeek.MONDAY, 100L);
        printNumericMap(a);
        printNumericMap(b);
        printNumericMap(c);
        Map<Object, Number> target = new HashMap<>();
        copyEntries(a, target);
        System.out.println("Після копіювання: " + target);
    }
    public static void printNumericMap(Map<?, ? extends Number> map) {
        for (Map.Entry<?, ? extends Number> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " — " + entry.getValue());
        }
    }
    public static <K, V> void copyEntries(Map<? extends K, ? extends V> source,
                                          Map<? super K, ? super V> target) {
        for (Map.Entry<? extends K, ? extends V> entry : source.entrySet()) {
            target.put(entry.getKey(), entry.getValue());
        }
    }
}
