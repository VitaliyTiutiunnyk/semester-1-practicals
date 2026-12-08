package semester1.practice14;

import java.util.HashMap;
import java.util.Map;

public class Task20 {
    public static void run(){
        Map<String, Integer> sales = new HashMap<>();
        sales.put("Телефон", 15);
        sales.put("Ноутбук", 7);
        sales.put("Мишка", 30);
        System.out.println("Сума продажів: " + sumValues(sales));
        System.out.println("Найбільше продажів: " + findKeyWithMaxValue(sales));

        Map<Integer, Double> payments = new HashMap<>();
        payments.put(1, 1200.5);
        payments.put(2, 3400.0);
        payments.put(3, 800.75);
        System.out.println("Сума транзакцій: " + sumValues(payments));
        System.out.println("Найбільша транзакція: " + findKeyWithMaxValue(payments));
    }

    public static <K, V extends Number> double sumValues(Map<K, V> map) {
        double sum = 0;
        for (V value : map.values()) {
            sum += value.doubleValue();
        }
        return sum;
    }

    public static <K, V extends Number> K findKeyWithMaxValue(Map<K, V> map) {
        K bestKey = null;
        double max = Double.NEGATIVE_INFINITY;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            double value = entry.getValue().doubleValue();
            if (value > max) {
                max = value;
                bestKey = entry.getKey();
            }
        }
        return bestKey;
    }
}
