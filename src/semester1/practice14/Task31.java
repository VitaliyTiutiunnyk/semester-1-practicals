package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task31 {
    public static void run(){
        System.out.println("abacabad -> " + findFirstUniqueChar("abacabad"));
        System.out.println("swiss -> " + findFirstUniqueChar("swiss"));
        System.out.println("aabb -> " + findFirstUniqueChar("aabb"));
    }

    public static Character findFirstUniqueChar(String text) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> entry : counts.entrySet()) {
            if (entry.getValue() == 1) {
                return entry.getKey();
            }
        }
        return null;
    }
}
