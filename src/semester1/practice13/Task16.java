package semester1.practice13;

import java.util.HashMap;
import java.util.Map;

public class Task16 {
    public static void run(){
        String[] categories = {"Їжа", "Техніка", "Їжа", "Одяг", "Техніка", "Їжа"};
        double[] amounts = {250.0, 12000.0, 180.5, 1500.0, 4500.0, 320.0};
        HashMap<String, Double> totalByCategory = new HashMap<>();
        for (int i=0; i < categories.length;i++){
            String cat = categories[i];
            double amount = amounts[i];
            totalByCategory.put(cat, totalByCategory.getOrDefault(cat, 0.0) + amount);
        }
        String maxCategory = "";
        double max = 0;
        for (Map.Entry<String, Double> maximum: totalByCategory.entrySet()){
            if (maximum.getValue()>max){
                max=maximum.getValue();
                maxCategory=maximum.getKey();
            }
        }
        System.out.println("Найбільші витрати: "+maxCategory+"--"+max);
    }
}
