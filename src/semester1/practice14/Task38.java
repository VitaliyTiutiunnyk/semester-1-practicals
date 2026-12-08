package semester1.practice14;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task38 {
    public static void run(){
        List<String> words = List.of("eat", "tea", "tan", "ate", "nat", "bat", "tab");
        Map<String, List<String>> groups = groupAnagrams(words);
        for (Map.Entry<String, List<String>> entry : groups.entrySet()) {
            System.out.println(entry.getKey() + " -- " + entry.getValue());
        }
    }
    public static Map<String, List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> result = new HashMap<>();
        for (String word : words) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            result.computeIfAbsent(key, k -> new java.util.ArrayList<>()).add(word);
        }
        return result;
    }
}
