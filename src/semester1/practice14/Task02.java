package semester1.practice14;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Task02 {
    public static void run(){
        LinkedHashMap<String, Double> products = new LinkedHashMap<>();
        products.put("Телефон", 15000.0);
        products.put("Мишка", 800.0);
        products.put("Клавіатура", 1200.0);
        products.put("Монітор", 7500.0);
        products.put("Навушники", 2500.0);
        int count=0;
        for (String product: products.keySet()){
            System.out.print("Назва: "+product+"\t");
            count++;
            if (count%3==0){
                System.out.println();
            }
        }
        double sum=0;
        for (Double nums: products.values()){
            sum+=nums;
        }
        System.out.println();
        System.out.println("Загальна сума: "+sum);
        String expensiveProduct = "";
        double maxPrice = 0;
        for (Map.Entry<String, Double> entry : products.entrySet()) {
            if (entry.getValue() > maxPrice) {
                maxPrice = entry.getValue();
                expensiveProduct = entry.getKey();
            }
        }

        System.out.println("Найдорожчий товар: " + expensiveProduct);
        System.out.println("Ціна: " + maxPrice);
        Map<String, Integer> map = new HashMap<>();
        System.out.println(map instanceof Map);
        //Collection<Integer> collection = map;
        // Map не успадковує інтерфейс Collection.
        // Тому об'єкт типу Map не можна присвоїти змінній Collection.
    }

}
