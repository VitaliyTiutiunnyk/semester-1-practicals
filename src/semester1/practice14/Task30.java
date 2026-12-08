package semester1.practice14;

import java.util.HashMap;
import java.util.Map;

public class Task30 {
    public static void run(){
        int n = 35;
        naiveCalls = 0;
        long start = System.nanoTime();
        long naiveResult = fibNaive(n);
        long naiveTime = System.nanoTime() - start;
        System.out.println("Naive fib(" + n + ") = " + naiveResult);
        System.out.println("Naive викликів: " + naiveCalls);
        System.out.println("Naive час (мс): " + naiveTime / 1000000.0);

        memoCalls = 0;
        start = System.nanoTime();
        long memoResult = fibMemo(n, new HashMap<>());
        long memoTime = System.nanoTime() - start;
        System.out.println("Memo fib(" + n + ") = " + memoResult);
        System.out.println("Memo викликів: " + memoCalls);
        System.out.println("Memo час (мс): " + memoTime / 1000000.0);
    }

    private static long naiveCalls = 0;
    private static long memoCalls = 0;

    public static long fibNaive(int n) {
        naiveCalls++;
        if (n <= 1) {
            return n;
        }
        return fibNaive(n - 1) + fibNaive(n - 2);
    }

    public static long fibMemo(int n, Map<Integer, Long> cache) {
        memoCalls++;
        if (n <= 1) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        long value = fibMemo(n - 1, cache) + fibMemo(n - 2, cache);
        cache.put(n, value);
        return value;
    }
}
