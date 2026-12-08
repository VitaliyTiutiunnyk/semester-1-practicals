package semester1.practice14;

import java.util.concurrent.ConcurrentHashMap;

public class Task15 {
    public static void run(){
        ConcurrentHashMap<String, Integer> endpointHits = new ConcurrentHashMap<>();
        Thread[] threads = new Thread[4];

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 10000; j++) {
                    endpointHits.merge("/api/orders", 1, Integer::sum);
                }
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Фінальне значення: " + endpointHits.get("/api/orders"));
    }
}
