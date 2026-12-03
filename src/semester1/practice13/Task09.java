package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task09 {
    public static void run(){
        HashMap<String, Double> prices = new HashMap<>(Map.of(
                "Монітор", 3100.0,
                "Миша", 950.0,
                "Клавіатура", 1350.0,
                "Коврик", 530.50,
                "Навушники", 1700.99
        ));
        applyPercentChange(prices , 10);
        applyPercentChange(prices , -5);
        System.out.println(prices);
    }
    public static void applyPercentChange(HashMap<String, Double> prices, double percent){

        for (Map.Entry<String, Double> pri: prices.entrySet()){
            double price = pri.getValue();
            double newPrice= price* (1 + percent / 100.0);
            pri.setValue(newPrice);

        }
    }
}
