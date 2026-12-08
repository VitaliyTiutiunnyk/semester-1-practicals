package semester1.practice14;

import java.util.HashMap;
import java.util.Map;

public class Task29 {
    public static void run(){
        System.out.println("listen/silent: " + areAnagrams("listen", "silent"));
        System.out.println("літо/тіло: " + areAnagrams("літо", "тіло"));
        System.out.println("java/test: " + areAnagrams("java", "test"));
    }
    public static boolean areAnagrams(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        Map<Character, Integer> counts = new HashMap<>();
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < b.length(); i++) {
            char c = b.charAt(i);
            if (!counts.containsKey(c)) {
                return false;
            }
            counts.put(c, counts.get(c) - 1);
            if (counts.get(c) == 0) {
                counts.remove(c);
            }
        }
        return counts.isEmpty();
    }
}
