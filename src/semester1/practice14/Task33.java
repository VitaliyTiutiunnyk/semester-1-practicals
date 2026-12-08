package semester1.practice14;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Task33 {
    public static void run(){
        Map<Integer, String> documents = new HashMap<>();
        documents.put(1, "Java map generics");
        documents.put(2, "Map tree hash");
        documents.put(3, "Generics wildcards");
        documents.put(4, "Java collections map");
        Map<String, Set<Integer>> index = new HashMap<>();
        for (Map.Entry<Integer, String> doc : documents.entrySet()) {
            for (String word : doc.getValue().split(" ")) {
                String key = word.toLowerCase();
                index.computeIfAbsent(key, k -> new TreeSet<>()).add(doc.getKey());
            }
        }
        System.out.println("Індекс: " + index);
        System.out.println("map -> " + searchWord(index, "map"));
        System.out.println("java -> " + searchWord(index, "java"));
    }
    public static Set<Integer> searchWord(Map<String, Set<Integer>> index, String word) {
        return index.getOrDefault(word.toLowerCase(), new TreeSet<>());
    }
}
