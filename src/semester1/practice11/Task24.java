package semester1.practice11;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Task24 {
    public static void run() {
        List<String> list = new ArrayList<>(List.of("Java", "C++", "Java", "Python", "Java"));
        System.out.println("Початковий список: " + list);

        int replaced = replaceAllValues(list, "Java", "Kotlin");
        System.out.println("Після заміни Java на Kotlin: " + list);
        System.out.println("Кількість виконаних замін: " + replaced);
    }

    public static int replaceAllValues(List<String> list, String oldValue, String newValue) {
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(list.get(i), oldValue)) {
                list.set(i, newValue);
                count++;
            }
        }
        return count;
    }
}
