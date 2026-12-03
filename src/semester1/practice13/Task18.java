package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task18 {
    public static void run(){
        HashMap<String, Integer> warehouse = new HashMap<>(Map.of(
                "Монітор", 1,
                "Миша", 10,
                "Клавіатура", 0,
                "Навушники", 15
        ));
        HashMap<String, Integer> order = new HashMap<>(Map.of(
                "Монітор", 0,
                "Миша", 9,
                "Клавіатура", 0,
                "Навушники", 0
        ));
        if (canFulfillOrder(warehouse, order)){
            for (Map.Entry<String, Integer> item : order.entrySet()){
                String name = item.getKey();
                int needed = item.getValue();
                warehouse.put(name, warehouse.get(name) - needed);
            }
            System.out.println("Замовлення виконано!");
            System.out.println("Залишки: " + warehouse);
        }else {
            for (Map.Entry<String, Integer> item : order.entrySet()) {
                String name = item.getKey();
                int needed = item.getValue();
                if (warehouse.getOrDefault(name, 0) < needed) {
                    System.out.println("Не вистачає: " + name);
                }
            }
        }
    }
    public static boolean canFulfillOrder(HashMap<String, Integer> warehouse, HashMap<String, Integer> order){
        for (Map.Entry<String, Integer> item: order.entrySet()){
            String name = item.getKey();
            int needed = item.getValue();
            if (warehouse.getOrDefault(name, 0) < needed) {
                return false;
            }

        }
        return true;
    }
}
