package semester1.practice14;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Task19 {
    public static void run(){
        Map<String, Integer> words = new HashMap<>();
        words.put("banana", 2);
        words.put("apple", 5);
        words.put("cherry", 1);
        System.out.println("Відсортовано: " + sortByKey(words));
        System.out.println("Макс ключ: " + findMaxKey(words));

        Map<Integer, String> numbers = new HashMap<>();
        numbers.put(30, "тридцять");
        numbers.put(10, "десять");
        numbers.put(20, "двадцять");
        System.out.println("Відсортовано: " + sortByKey(numbers));
        System.out.println("Макс ключ: " + findMaxKey(numbers));
    }

    public static <K extends Comparable<K>, V> TreeMap<K, V> sortByKey(Map<K, V> input) {
        return new TreeMap<>(input);
    }

    public static <K extends Comparable<K>, V> K findMaxKey(Map<K, V> map) {
        K max = null;
        for (K key : map.keySet()) {
            if (max == null || key.compareTo(max) > 0) {
                max = key;
            }
        }
        return max;
    }
}
