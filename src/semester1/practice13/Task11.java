package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task11 {
    public static void run(){
        HashMap<String, Integer> results = new HashMap<>(Map.of(
                "Анастасія", 100,
                "Васік", 75,
                "Мар'яна", 65,
                "Катя", 55,
                "Діана", 45,
                "Яна", 35,
                "Аня", 1
        ));

        System.out.println(results);
        HashMap<String, Integer> passed = filterPassed(results, 60);
        System.out.println("_____Успішно склали_____");
        System.out.println(passed);
    }
    public static HashMap<String, Integer> filterPassed(HashMap<String, Integer> all, int minScore){
        HashMap<String, Integer> passed = new HashMap<>();
        for (Map.Entry<String, Integer> score: all.entrySet()){
            if (score.getValue() >= minScore){
                passed.put(score.getKey(), score.getValue());
            }
        }
        return passed;
    }
}
