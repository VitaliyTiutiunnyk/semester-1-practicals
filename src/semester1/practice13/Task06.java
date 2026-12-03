
package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task06 {
    public static void run(){
        HashMap<String, Integer> bonuses = new HashMap<>(Map.of(
                "Анастасія", 100,
                "Віталій", 99,
                "New member", 0
        ));
        addPoints(bonuses, "New member", 101);
        addPoints(bonuses, "Анастасія", 55);
        spendPoints(bonuses, "Анастасія", 100 );
        spendPoints(bonuses, "Віталій", 1000);
        addPoints(bonuses, "Lol", 1000);
        System.out.println(bonuses);
    }
    public static void addPoints(HashMap<String, Integer> map, String client, int points){
        if (points > 0) map.put(client, map.getOrDefault(client, 0) + points);
        else System.out.println("Недостатньо поінтів");
    }
    public static boolean spendPoints(HashMap<String, Integer> map, String client, int cost){
        if (map == null || client == null || cost < 0) {
            return false;
        }
        Integer currentPoints = map.get(client);
        if (currentPoints == null || currentPoints < cost) {
            return false;
        }
        map.put(client, currentPoints - cost);
        return true;
    }
}
