package semester1.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Task2WarehouseInventory {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();

        System.out.println("================ 📦 СКЛАД ТОВАРІВ (WAREHOUSE) ================");

        warehouse.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000.0), 3);
        warehouse.addProduct(new Product("SKU-2", "Мишка Logitech", 1200.0), 5);
        warehouse.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500.0), 2);
        warehouse.addProduct(new Product("SKU-4", "Кабель USB-C", 250.0), 4);

        System.out.println("Початкова вартість складу (" + warehouse.getStockCopy().size()
                + " позиції): " + money(warehouse.getTotalInventoryValue()) + " грн");

        System.out.println();
        System.out.println("--- Операції руху товарів ---");

        if (warehouse.restock("SKU-2", 3)) {
            System.out.println("  ➕ Поповнення SKU-2 (+3 шт.) -> залишок: "
                    + warehouse.getStockCopy().get("SKU-2"));
        }
        if (warehouse.sell("SKU-1", 1)) {
            System.out.println("  ✅ Продаж SKU-1 (-1 шт.)     -> залишок: "
                    + warehouse.getStockCopy().get("SKU-1"));
        }
        if (warehouse.sell("SKU-3", 2)) {
            System.out.println("  ✅ Продаж SKU-3 (-2 шт.)     -> залишок: "
                    + warehouse.getStockCopy().get("SKU-3"));
        }
        if (!warehouse.sell("SKU-4", 10)) {
            System.out.println("  ⚠️ Відхилено продаж SKU-4 (10 шт.) — на складі лише "
                    + warehouse.getStockCopy().get("SKU-4") + " шт.!");
        }
        if (warehouse.sell("SKU-4", 4)) {
            System.out.println("  ✅ Продаж SKU-4 (-4 шт.)     -> залишок: "
                    + warehouse.getStockCopy().get("SKU-4"));
        }

        System.out.println();
        System.out.println("--- Очищення нульових залишків через Iterator ---");

        List<String> emptySkus = emptySkus(warehouse);
        int removed = warehouse.removeOutOfStock();
        System.out.println("  🗑️ Видалено позицій із залишком 0: " + removed
                + " (" + String.join(", ", emptySkus) + ")");
        System.out.println("  • Активних позицій залишилось: " + warehouse.getStockCopy().size());

        for (Map.Entry<String, Integer> entry : warehouse.getStockCopy().entrySet()) {
            Product product = warehouse.getProduct(entry.getKey());
            System.out.println("  • " + entry.getKey() + " (" + product.getName() + "): "
                    + entry.getValue() + " шт. x "
                    + String.format(Locale.US, "%8.2f", product.getPrice())
                    + " = " + money(product.getPrice() * entry.getValue()) + " грн");
        }

        System.out.println("  💰 Підсумкова вартість складу: "
                + money(warehouse.getTotalInventoryValue()) + " грн");
        System.out.println("==============================================================");
    }

    private static String money(double value) {
        return String.format(Locale.US, "%.2f", value);
    }

    private static List<String> emptySkus(Warehouse warehouse) {
        List<String> skus = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : warehouse.getStockCopy().entrySet()) {
            if (entry.getValue() == 0) {
                skus.add(entry.getKey());
            }
        }
        Collections.sort(skus);
        return skus;
    }
}

class Product {
    private String sku;
    private String name;
    private double price;

    Product(String sku, String name, double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Ціна товару має бути більшою за нуль: " + price);
        }
        this.sku = sku;
        this.name = name;
        this.price = price;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return sku + " | " + name + " | " + price + " грн";
    }
}

class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product product, int initialQty) {
        if (product == null || initialQty < 0 || catalog.containsKey(product.getSku())) {
            return false;
        }
        catalog.put(product.getSku(), product);
        stock.put(product.getSku(), initialQty);
        return true;
    }

    public boolean restock(String sku, int amount) {
        if (!catalog.containsKey(sku) || amount <= 0) {
            return false;
        }
        stock.put(sku, stock.getOrDefault(sku, 0) + amount);
        return true;
    }

    public boolean sell(String sku, int qty) {
        if (qty <= 0 || stock.getOrDefault(sku, 0) < qty) {
            return false;
        }
        stock.put(sku, stock.getOrDefault(sku, 0) - qty);
        return true;
    }

    public int removeOutOfStock() {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> iterator = stock.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            if (entry.getValue() == 0) {
                catalog.remove(entry.getKey());
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalInventoryValue() {
        double total = 0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            Product product = catalog.get(entry.getKey());
            if (product != null) {
                total += product.getPrice() * entry.getValue();
            }
        }
        return total;
    }

    public HashMap<String, Integer> getStockCopy() {
        return new HashMap<>(stock);
    }

    public Product getProduct(String sku) {
        return catalog.get(sku);
    }
}
