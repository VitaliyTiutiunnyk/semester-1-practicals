package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task17 {
    public static void run(){
        HashMap<String, Integer> warehouseA =new HashMap<>(Map.of(
                "Монітор", 3100,
                "Миша", 950,
                "Клавіатура", 1350,
                "Навушники", 1700
        ));
        HashMap<String, Integer> warehouseB = new HashMap<>(Map.of(
                "Монітор", 3500,
                "Коврик", 550,
                "Мікрофон", 750,
                "Клавіатура", 1150
        ));
       HashMap<String, Integer> finall =(mergeStocks(warehouseA, warehouseB));
        System.out.println(finall);
    }
    public static HashMap<String, Integer> mergeStocks(HashMap<String, Integer> a, HashMap<String, Integer> b){
        HashMap<String, Integer> result = new HashMap<>(a);
        for (Map.Entry<String, Integer> all: b.entrySet()){
            result.merge(all.getKey(), all.getValue(), Integer::sum);
        }
        return result;

    }
}
