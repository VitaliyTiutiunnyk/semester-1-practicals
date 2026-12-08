package semester1.practice14;
import java.util.*;
public class Task01 {
    public static void run(){
        String[] cities ={"Київ (2950)", "Львів (720)", "Одеса (1010)",
                "Дніпро (980)", "Харків (1420)", "Вінниця (370)"};
        Map<String, Integer> hashCities = new HashMap<>();
        Map<String, Integer> linkedCities = new LinkedHashMap<>();
        Map<String, Integer> treeCities = new TreeMap<>();
        for (String city : cities) {
            String[] parts = city.split(" \\(");
            String name = parts[0];
            Integer population = Integer.parseInt(parts[1].replace(")", ""));
            hashCities.put(name, population);
            linkedCities.put(name, population);
            treeCities.put(name, population);
        }
        System.out.println("HashMap: " + hashCities);
        System.out.println("LinkedHashMap: " + linkedCities);
        System.out.println("TreeMap: " + treeCities);
        // HashMap не гарантує порядок зберігання елементів.
        // LinkedHashMap зберігає порядок додавання елементів.
        // TreeMap автоматично сортує ключі за алфавітом.



    }
}
