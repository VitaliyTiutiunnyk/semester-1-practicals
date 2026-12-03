package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Task30 {
    public static void runFinalSummary(){
        HashMap<String, Product> products = new HashMap<>();
        products.put("SKU-1", new Product("SKU-1", "Ноутбук", 28000));
        products.put("SKU-2", new Product("SKU-2", "Мишка", 1200));
        products.put("SKU-3", new Product("SKU-3", "Клавіатура", 3500));

        System.out.println("Товари в каталозі:");
        for (Map.Entry<String, Product> entry : products.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue().getName()
                    + ", " + entry.getValue().getPrice() + " грн");
        }

        HashMap<String, Integer> categoryCount = new HashMap<>();
        for (String category : List.of("Техніка", "Аксесуари", "Техніка", "Аксесуари", "Техніка")) {
            categoryCount.put(category, categoryCount.getOrDefault(category, 0) + 1);
        }
        System.out.println("Частота категорій: " + categoryCount);

        HashMap<String, Integer> stock = new HashMap<>();
        stock.put("SKU-1", 2);
        stock.put("SKU-2", 0);
        stock.put("SKU-3", 5);
        stock.put("SKU-4", 0);

        Iterator<Map.Entry<String, Integer>> iterator = stock.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            if (entry.getValue() == 0) {
                System.out.println("Видалено позицію без залишку: " + entry.getKey());
                iterator.remove();
            }
        }
        System.out.println("Залишки після очищення: " + stock);

        HashMap<String, Product> copy = new HashMap<>(products);
        copy.clear();
        System.out.println("Після clear() копії товарів у каталозі: " + products.size()
                + ", у копії: " + copy.size());

        HashMap<String, Shape> shapes = new HashMap<>();
        shapes.put("C-1", new Circle("C-1", 3.0));
        shapes.put("R-1", new Rectangle("R-1", 2.0, 4.0));

        double totalArea = 0;
        for (Shape shape : shapes.values()) {
            totalArea += shape.getArea();
        }
        System.out.println("Сумарна площа фігур у HashMap: " + totalArea);
    }
}
