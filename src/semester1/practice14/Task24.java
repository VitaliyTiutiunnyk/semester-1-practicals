package semester1.practice14;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Predicate;

public class Task24 {
    public static void run(){
        Map<String, Double> products = new LinkedHashMap<>();
        products.put("Хліб", 25.0);
        products.put("Ноутбук", 25000.0);
        products.put("Мишка", 600.0);
        System.out.println("Дорогі товари: " + filterMap(products, e -> e.getValue() > 500.0));
        System.out.println("Вихідна мапа: " + products);
        Map<Integer, String> numbers = new LinkedHashMap<>();
        numbers.put(1, "один");
        numbers.put(2, "два");
        numbers.put(3, "три");
        numbers.put(4, "чотири");
        System.out.println("Парні ключі: " + filterMap(numbers, e -> e.getKey() % 2 == 0));
    }
    public static <K, V> Map<K, V> filterMap(Map<K, V> source,
                                             Predicate<Map.Entry<K, V>> condition) {
        Map<K, V> result = new LinkedHashMap<>();
        for (Map.Entry<K, V> entry : source.entrySet()) {
            if (condition.test(entry)) {
                result.put(entry.getKey(), entry.getValue());
            }
        }
        return result;
    }
}
