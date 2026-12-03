package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task13 {
    public static void run(){
        String line = "Java це мова і Java це інструмент і Java це круто";
        String[] words = line.toLowerCase().split(" ");
        HashMap<String, Integer> frequency = new HashMap<>();
        String maxWord = "";
        int maxCount = 0;
        for (String word : words) {
            int count = frequency.getOrDefault(word, 0) + 1;
            frequency.put(word, count);

            if (count > maxCount) {
                maxCount = count;
                maxWord = word;
            }
        }
        System.out.println(frequency);
        System.out.println(maxWord);
    }
}
