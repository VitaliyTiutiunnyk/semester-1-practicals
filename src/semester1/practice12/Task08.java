package semester1.practice12;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task08 {
    public static void run(){
        List<Integer> arrayList = new ArrayList<>();
        Set<Integer> hashSet = new HashSet<>();
        for (int i = 0; i < 100000; i++) {
            arrayList.add(i);
            hashSet.add(i);
        }
        long startArray = System.nanoTime();
        for (int j=90000; j<100000; j++){
            arrayList.contains(j);
        }
        long endArray = System.nanoTime();
        long arrayTime = endArray - startArray;
        long startSet = System.nanoTime();
        for (int j=90000; j<100000; j++){
            hashSet.contains(j);
        }
        long endSet= System.nanoTime();
        long setTime = endSet - startSet;
        System.out.println("ArrayList: " + arrayTime / 1_000_000.0 + " мс");
        System.out.println("HashSet: " + setTime / 1_000_000.0 + " мс");

        System.out.println("HashSet швидший у " +
                (double) arrayTime / setTime + " разів");


    }
}
