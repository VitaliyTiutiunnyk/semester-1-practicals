package semester1.practice11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task36 {
    public static void run() {
        List<String> first = new ArrayList<>(List.of("Java", "Python", "C++"));
        List<String> second = new ArrayList<>(List.of("Python", "Kotlin", "Java", "Go"));

        String[] merged = mergeUniqueToArray(first, second);

        System.out.println("Перший список: " + first);
        System.out.println("Другий список: " + second);
        System.out.println("Об'єднаний масив без дублікатів: " + Arrays.toString(merged));
        System.out.println("Кількість унікальних елементів: " + merged.length);
    }

    public static String[] mergeUniqueToArray(List<String> first, List<String> second) {
        var merged = new ArrayList<String>();
        for (String item : first) {
            if (!merged.contains(item)) {
                merged.add(item);
            }
        }
        for (String item : second) {
            if (!merged.contains(item)) {
                merged.add(item);
            }
        }
        return merged.toArray(new String[0]);
    }
}
