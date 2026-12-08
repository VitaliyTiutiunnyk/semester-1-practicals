package semester1.practice14;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Task37 {
    public static void run(){
        HashMap<String, Double> productPrices = new HashMap<>();
        TreeMap<Double, List<String>> priceIndex = new TreeMap<>();
        addProduct(productPrices, priceIndex, "P1", 1200.0);
        addProduct(productPrices, priceIndex, "P2", 500.0);
        addProduct(productPrices, priceIndex, "P3", 1500.0);
        addProduct(productPrices, priceIndex, "P4", 300.0);
        addProduct(productPrices, priceIndex, "P5", 500.0);
        addProduct(productPrices, priceIndex, "P6", 1800.0);
        System.out.println("Ціна P2: " + productPrices.get("P2"));
        System.out.println("Товари в діапазоні 500-1500: " + priceIndex.subMap(500.0, true, 1500.0, true));
    }
    public static void addProduct(HashMap<String, Double> prices, TreeMap<Double, List<String>> index,
                                  String sku, double price) {
        prices.put(sku, price);
        index.computeIfAbsent(price, k -> new ArrayList<>()).add(sku);
    }
}
