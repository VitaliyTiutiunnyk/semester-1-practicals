package semester1.practice14;

import java.util.Hashtable;
import java.util.concurrent.ConcurrentHashMap;

public class Task14 {
    public static void run(){
        Hashtable<String, Integer> hashtable = new Hashtable<>();
        ConcurrentHashMap<String, Integer> concurrentHashMap = new ConcurrentHashMap<>();

        try {
            hashtable.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("Hashtable не приймає null ключ");
        }
        try {
            hashtable.put("a", null);
        } catch (NullPointerException e) {
            System.out.println("Hashtable не приймає null значення");
        }
        try {
            concurrentHashMap.put(null, 1);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap не приймає null ключ");
        }
        try {
            concurrentHashMap.put("a", null);
        } catch (NullPointerException e) {
            System.out.println("ConcurrentHashMap не приймає null значення");
        }

        int n = 100000;
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            hashtable.put("k" + i, i);
            hashtable.get("k" + i);
        }
        long hashtableTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            concurrentHashMap.put("k" + i, i);
            concurrentHashMap.get("k" + i);
        }
        long concurrentTime = System.nanoTime() - start;

        System.out.println("Hashtable час (мс): " + hashtableTime / 1000000.0);
        System.out.println("ConcurrentHashMap час (мс): " + concurrentTime / 1000000.0);
    }
}
