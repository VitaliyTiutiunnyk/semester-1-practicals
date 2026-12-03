package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Task15 {
    public static void run(){
        ArrayList<String> ballots = new ArrayList<>(List.of(
                "Віталій", "Анастасія", "Віталій", "Анастасія",
                "Віталій", "Анастасія", "Віталій", "Анастасія",
                "Анастасія", "Васік", "Васік", "Васік"
        ));
        HashMap<String, Integer> tally = new HashMap<>();
        for (String name:ballots){
            tally.put(name, tally.getOrDefault(name, 0)+1);

        }
        String winner=""; int maxCount=0;
        for (Map.Entry<String , Integer> res : tally.entrySet()){
            String name = res.getKey();
            int count = res.getValue();
            if (count>maxCount){
                maxCount=count;
                winner = name;
            }
            double percentage = (double) count / ballots.size() * 100;
            System.out.println(name + " — " + count + " голосів (" + percentage + "%)");
        }
        System.out.println("Переможець: " + winner);
        System.out.println("Кількість голосів: " + maxCount);



    }
}
