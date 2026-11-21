package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task35 {
    public static void run() {
        List<String> letters = new ArrayList<>(List.of("A", "B", "C", "D", "E"));
        System.out.println("Початковий список літер: " + letters);
        reverseInPlace(letters);
        System.out.println("Після розвороту на місці: " + letters);

        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4));
        System.out.println("Початковий список чисел: " + numbers);
        reverseInPlace(numbers);
        System.out.println("Після розвороту на місці: " + numbers);
    }

    public static <T> void reverseInPlace(List<T> list) {
        for (int i = 0; i < list.size() / 2; i++) {
            T temp = list.get(i);
            list.set(i, list.get(list.size() - 1 - i));
            list.set(list.size() - 1 - i, temp);
        }
    }
}
