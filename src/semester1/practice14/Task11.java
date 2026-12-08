package semester1.practice14;

import java.time.DayOfWeek;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class Task11 {
    public static void testNullSupport() {
        HashMap<String, String> hashMap = new HashMap<>();
        TreeMap<String, String> treeMap = new TreeMap<>();
        EnumMap<DayOfWeek, String> enumMap = new EnumMap<>(DayOfWeek.class);
        ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        System.out.printf("%-20s %-15s %-15s%n", "Map", "null-ключ", "null-значення");
        System.out.println("-----------------------------------------------");
        hashMap.put(null, "Value");
        hashMap.put("Key", null);
        System.out.printf("%-20s %-15s %-15s%n", "HashMap", "Дозволено", "Дозволено");

        try {
            treeMap.put(null, "Value");
        } catch (NullPointerException e) {
            System.out.println("TreeMap: null-ключ заборонено");
        }

        treeMap.put("Key", null);
        System.out.println("TreeMap: null-значення дозволено");

        try {
            enumMap.put(null, "Value");
        } catch (NullPointerException e) {
            System.out.println("EnumMap: null-ключ заборонено");
        }

        enumMap.put(DayOfWeek.MONDAY, null);
        System.out.println("EnumMap: null-значення дозволено");

        try {
            concurrentHashMap.put(null, "Value");
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap: null-ключ заборонено");
        }

        try {
            concurrentHashMap.put("Key", null);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap: null-значення заборонено");
        }
    }
}
