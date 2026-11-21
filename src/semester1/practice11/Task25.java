package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task25 {
    public static void run() {
        demonstrateTypeInference();
    }

    public static void demonstrateTypeInference() {
        List<Integer> list1 = new ArrayList<>();
        var list2 = new ArrayList<Integer>();
        var names = new ArrayList<String>(List.of("Анна", "Богдан"));

        list1.add(10);
        list2.add(20);
        names.add("Віталій");

        System.out.println("Класичний запис List<Integer> з diamond: " + list1);
        System.out.println("Запис через var для цілих чисел: " + list2);
        System.out.println("Запис через var для рядків: " + names);
    }
}
