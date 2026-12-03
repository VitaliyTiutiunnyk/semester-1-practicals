package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task08 {
    public static void run(){
        HashMap<String, Double> menu = new HashMap<>(Map.of(
                "Борщ", 130.50,
                "Цезарь", 160.50,
                "Терамісу", 143.20,
                "Шаурма", 165.10,
                "Хот-дог", 110.10,
                "Babe", 10000.10
        ));
        String maxName = "";
        double maxPrice = Double.MIN_VALUE;
        String minName = "";
        double minPrice = Double.MAX_VALUE;
        double sum = 0;
        for (Map.Entry<String, Double> men: menu.entrySet()){
            String name = men.getKey();
            double price = men.getValue();
            if (price>maxPrice){
                maxPrice=price;
                maxName=name;
            }
            if (price<minPrice){
                minPrice = price;
                minName = name;
            }
            sum+=price;
        }
        double average = sum/ menu.size();
        System.out.println("Найдорожча страва: "+maxName+"__"+maxPrice);
        System.out.println("Найдешевша страва: "+minName+"__"+minPrice);
        System.out.println("Середня ціна по меню: "+average);

    }
}
