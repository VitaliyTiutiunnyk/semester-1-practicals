package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task34 {
    public static void run(){
        SimpleLruCache<String, String> cache = new SimpleLruCache<>(3);
        String[] requests = {"a", "b", "a", "c", "d", "a"};
        for (String key : requests) {
            String value = cache.fetch(key);
            if (value == null) {
                cache.put(key, "value-" + key);
            }
        }
        System.out.println("Кеш: " + cache);
        System.out.println("Влучання: " + cache.getHits());
        System.out.println("Промахи: " + cache.getMisses());
        System.out.println("Hit rate: " + cache.getHitRate() * 100 + "%");
    }
    static class SimpleLruCache<K, V> extends LinkedHashMap<K, V> {
        private final int maxCapacity;
        private int hits = 0;
        private int misses = 0;
        SimpleLruCache(int maxCapacity) {
            super(maxCapacity, 0.75f, true);
            this.maxCapacity = maxCapacity;
        }
        @Override
        protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
            return size() > maxCapacity;
        }
        public V fetch(K key) {
            if (containsKey(key)) {
                hits++;
            } else {
                misses++;
            }
            return get(key);
        }
        public int getHits() {
            return hits;
        }
        public int getMisses() {
            return misses;
        }
        public double getHitRate() {
            if (hits + misses == 0) {
                return 0;
            }
            return (double) hits / (hits + misses);
        }
    }
}
