package semester1.practice11;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Task18 {
    public static void run() {
        ArrayList<String> langs = new ArrayList<>(List.of("Java", "Python", "C++", "Java", "Kotlin", "Java"));

        System.out.println("Список мов програмування: " + langs);
        System.out.println("Чи містить список Kotlin: " + langs.contains("Kotlin"));
        System.out.println("Чи містить список Rust: " + langs.contains("Rust"));
        System.out.println("Індекс першого входження Java: " + langs.indexOf("Java"));
        System.out.println("Індекс останнього входження Java: " + langs.lastIndexOf("Java"));
        System.out.println("Скільки разів зустрічається Java: " + countOccurrences(langs, "Java"));
    }

    public static int countOccurrences(List<String> list, String target) {
        int count = 0;
        for (String item : list) {
            if (Objects.equals(item, target)) {
                count++;
            }
        }
        return count;
    }
}
