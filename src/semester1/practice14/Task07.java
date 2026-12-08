package semester1.practice14;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task07 {
    public static void run(){
        HashMap<String, Integer> scores = new HashMap<>(Map.of(
                "Анастасія", 90,
                "Васік", 85,
                "Віталій",93,
                "Макс", 90
        ));
        System.out.println(scores.getOrDefault("Віталій", 0));
        System.out.println(scores.getOrDefault("Олександр", 0));
        scores.putIfAbsent("Олександр", 75);
        HashMap<String, ArrayList<Integer>> grades = new HashMap<>();
        grades.computeIfAbsent("Анастасія", k -> new ArrayList<>()).add(95);
        grades.computeIfAbsent("Анастасія", k -> new ArrayList<>()).add(88);
        scores.replaceAll((k, v) -> Math.min(100, v + 5));
        System.out.println(scores);
        System.out.println(grades);
    }
}
