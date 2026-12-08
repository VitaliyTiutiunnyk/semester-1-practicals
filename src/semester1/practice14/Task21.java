package semester1.practice14;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Task21 {
    public static void run(){
        FrequencyCounter<String> words = new FrequencyCounter<>();
        String[] text = {"java", "map", "java", "set", "java", "map"};
        for (String word : text) {
            words.record(word);
        }
        System.out.println("java: " + words.getCount("java"));
        System.out.println("Найчастіше: " + words.getMostFrequent());
        System.out.println("Відсортовано: " + toSortedMap(words));

        FrequencyCounter<Character> letters = new FrequencyCounter<>();
        for (char c : "hello".toCharArray()) {
            letters.record(c);
        }
        System.out.println("Літери: " + letters.getCounts());
    }

    public static <T extends Comparable<T>> TreeMap<T, Integer> toSortedMap(FrequencyCounter<T> counter) {
        return new TreeMap<>(counter.getCounts());
    }

    static class FrequencyCounter<T> {
        private final Map<T, Integer> counts = new HashMap<>();

        public void record(T item) {
            counts.merge(item, 1, Integer::sum);
        }

        public int getCount(T item) {
            return counts.getOrDefault(item, 0);
        }

        public T getMostFrequent() {
            T best = null;
            int max = Integer.MIN_VALUE;
            for (Map.Entry<T, Integer> entry : counts.entrySet()) {
                if (entry.getValue() > max) {
                    max = entry.getValue();
                    best = entry.getKey();
                }
            }
            return best;
        }

        public Map<T, Integer> getCounts() {
            return new HashMap<>(counts);
        }
    }
}
