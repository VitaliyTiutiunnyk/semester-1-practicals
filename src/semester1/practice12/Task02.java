package semester1.practice12;

import java.util.*;

public class Task02 {
    public static void run() {
        String[] cities = {"Львів", "Київ", "Одеса", "Дніпро", "Харків", "Київ", "Львів", "Чернівці"};
        Set<String> cities1 = new HashSet<String>(List.of(cities));
        LinkedHashSet<String> cities2 = new LinkedHashSet<String>(List.of(cities));
        TreeSet<String> cities3 = new TreeSet<String>(List.of(cities));
        //Звичайним массив елементів, виведення по порядку індексів
        System.out.println(Arrays.toString(cities));
        //Порядок випадковий, дублікати відсутні
        System.out.println(cities1);
        //Порядок добавлення, дублікати відсутні
        System.out.println(cities2);
        //Порядок відстортований за алфавітом, дублікати відсутні
        System.out.println(cities3);




    }
}
