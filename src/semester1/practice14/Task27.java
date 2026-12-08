package semester1.practice14;

import java.util.HashSet;
import java.util.Set;

public class Task27 {
    public static void run(){
        int[] a = new int[20000];
        int[] b = new int[20000];
        for (int i = 0; i < a.length; i++) {
            a[i] = i;
            b[i] = i + 15000;
        }
        long start = System.nanoTime();
        int countNaive = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    countNaive++;
                    break;
                }
            }
        }
        long naiveTime = System.nanoTime() - start;
        start = System.nanoTime();
        Set<Integer> set = new HashSet<>();
        for (int value : a) {
            set.add(value);
        }
        int countFast = 0;
        for (int value : b) {
            if (set.contains(value)) {
                countFast++;
            }
        }
        long fastTime = System.nanoTime() - start;

        System.out.println("Наївний збігів: " + countNaive + ", час мс: " + naiveTime / 1000000.0);
        System.out.println("Швидкий збігів: " + countFast + ", час мс: " + fastTime / 1000000.0);
    }
}
