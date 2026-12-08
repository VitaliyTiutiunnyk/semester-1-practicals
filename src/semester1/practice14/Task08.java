package semester1.practice14;


import java.util.NavigableMap;
import java.util.TreeMap;

public class Task08 {
    public static void run(){
        NavigableMap<Double, String> tariffs = new TreeMap<>();
        tariffs.put(99.0, "Базовий");
        tariffs.put(149.0, "Стандарт");
        tariffs.put(249.0, "Комфорт");
        tariffs.put(399.0, "Преміум");
        tariffs.put(599.0, "Преміум+");
        tariffs.put(899.0, "VIP");
        System.out.println("Бюджетні тарифи:");
        System.out.println(tariffs.headMap(300.0, false));
        System.out.println("Преміум тарифи:");
        System.out.println(tariffs.tailMap(399.0, true));
        NavigableMap<Double, String> descending = tariffs.descendingMap();
        System.out.println("Зворотний порядок:");
        System.out.println(descending);
        descending.put(999.0, "Ultra VIP");
        System.out.println(tariffs);
    }
}
