package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task22 {
    public static void run() {
        ArrayList<Integer> numbers = new ArrayList<>(List.of(5, 12, 5, 8, 12, 20, 5));
        System.out.println("Список чисел із дублікатами: " + numbers);
        System.out.println("Список чисел без дублікатів: " + deduplicate(numbers));

        ArrayList<String> words = new ArrayList<>(List.of("Java", "C++", "Java", "Python", "C++"));
        System.out.println("Список слів із дублікатами: " + words);
        System.out.println("Список слів без дублікатів: " + deduplicate(words));
    }

    public static <T> ArrayList<T> deduplicate(List<T> source) {
        ArrayList<T> unique = new ArrayList<>();
        for (T item : source) {
            if (!unique.contains(item)) {
                unique.add(item);
            }
        }
        return unique;
    }
}
