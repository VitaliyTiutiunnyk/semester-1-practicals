package semester1.practice14;

import java.util.concurrent.ConcurrentHashMap;

public class Task12 {
    public static void run(){
        ConcurrentHashMap<String, Integer> wordFreq = new ConcurrentHashMap<>();
        String[] tags = {"java", "map", "generics", "java", "big-o", "map", "java"};

        wordFreq.putIfAbsent("kotlin", 1);
        wordFreq.putIfAbsent("kotlin", 99);
        System.out.println("putIfAbsent kotlin: " + wordFreq.get("kotlin"));

        for (String word : tags) {
            wordFreq.merge(word, 1, Integer::sum);
        }
        System.out.println("Частоти слів: " + wordFreq);

        wordFreq.compute("java", (k, v) -> v == null ? 0 : v * 10);
        System.out.println("Після compute для java: " + wordFreq.get("java"));
    }
}
