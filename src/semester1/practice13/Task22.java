package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task22 {
    public static void run(){
        StoreCatalog catalog = new StoreCatalog();
        catalog.addProduct(new Product("SKU-101", "Телефон", 15000));
        catalog.addProduct(new Product("SKU-102", "Мышка", 800));
        catalog.addProduct(new Product("SKU-103", "Клавиатура", 1200));
        System.out.println("Знайдений товар: " + catalog.findBySku("SKU-102"));
        System.out.println("Середня ціна: " + catalog.getAveragePrice());
        catalog.removeExpensive(5000);
        System.out.println("Після видалення дорогих товарів:");
        System.out.println(catalog);

    }
}
class StoreCatalog{
    private HashMap<String, Product> productsBySku = new HashMap<>();
    public double getAveragePrice(){
        double sum=0;
        if (productsBySku.isEmpty()) return 0;
        for (Map.Entry<String, Product> price: productsBySku.entrySet()){
           sum+=price.getValue().getPrice();
        }
        return sum/productsBySku.size();
    }
    public Product findBySku(String sku){
        return productsBySku.get(sku);
    }
    public void removeExpensive(double maxPrice){
        Iterator<Map.Entry<String, Product>> it =  productsBySku.entrySet().iterator();
        while (it.hasNext()){
            if (it.next().getValue().getPrice()>maxPrice) it.remove();
        }
    }
    public boolean addProduct(Product p){
        if (productsBySku.containsKey(p.getSku()))return false;
        productsBySku.put(p.getSku(), p);
        return true;
    }
    @Override
    public String toString() {
        return productsBySku.toString();
    }
}
class Product{
    private String sku;
    private String name;
    private double price;
    Product(String sku, String name, double price){
        this.sku=sku;
        this.name=name;
        this.price=price;
    }

    @Override
    public String toString() {
        return
                "Name: "+getName()+" | "+
                "Price: "+getPrice()+" | ";


    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public String getSku() {
        return sku;
    }
}

