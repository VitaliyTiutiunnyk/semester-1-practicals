package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task07 {
    public static void run(){
        HashMap<String, Integer> grades = new HashMap<>(Map.of(
                "Java", 50,
                "Math", 65,
                "Art" , 100,
                "History", 99,
                "English", 82
        ));
        System.out.println(grades.keySet());
        System.out.println(grades.values());
        int sum = 0; double average = 0;
        for (Integer sums : grades.values()){
            sum+=sums;

        }
        average= (double) sum / grades.size();
        System.out.println("Сума оцінок: "+sum);
        System.out.println("Середній бал: "+average);
        for (Map.Entry<String, Integer> grade : grades.entrySet()){
            String name = grade.getKey();
            int grade1 = grade.getValue();
            System.out.println(name+": "+grade1);
        }
    }
}
