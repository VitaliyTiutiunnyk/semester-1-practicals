package semester1.practice14;

import java.util.ArrayList;
import java.util.HashMap;

public class Task26 {
    public static void run(){
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Boolean> map = new HashMap<>();
        for (int i = 0; i < 50000; i++) {
            list.add(i);
            map.put(i, true);
        }

        long start = System.nanoTime();
        for (int i = 25000; i < 35000; i++) {
            list.contains(i);
        }
        long listTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 25000; i < 35000; i++) {
            map.containsKey(i);
        }
        long mapTime = System.nanoTime() - start;

        System.out.println("ArrayList час мс: " + listTime / 1000000.0);
        System.out.println("HashMap час мс: " + mapTime / 1000000.0);
        System.out.println("Прискорення: " + (double) listTime / mapTime);
    }
}
