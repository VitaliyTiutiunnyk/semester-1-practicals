package semester1.practice14;

import java.util.HashMap;
import java.util.TreeMap;

public class Task28 {
    public static void run(){
        HashMap<Integer, Integer> hashMap = new HashMap<>();
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        int n = 100000;
        long start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            hashMap.put(i, i);
        }
        long hashPut = System.nanoTime() - start;
        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            treeMap.put(i, i);
        }
        long treePut = System.nanoTime() - start;
        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            hashMap.get(i);
        }
        long hashGet = System.nanoTime() - start;
        start = System.nanoTime();
        for (int i = 0; i < n; i++) {
            treeMap.get(i);
        }
        long treeGet = System.nanoTime() - start;
        System.out.println("HashMap put мс: " + hashPut / 1000000.0);
        System.out.println("TreeMap put мс: " + treePut / 1000000.0);
        System.out.println("HashMap get мс: " + hashGet / 1000000.0);
        System.out.println("TreeMap get мс: " + treeGet / 1000000.0);
    }
}
