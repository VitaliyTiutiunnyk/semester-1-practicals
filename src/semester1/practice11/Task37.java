package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task37 {
    public static void run() {
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        System.out.println("Початковий список: " + numbers);

        rotateRight(numbers, 2);
        System.out.println("Після зсуву праворуч на 2 позиції: " + numbers);

        rotateRight(numbers, 7);
        System.out.println("Після зсуву праворуч на 7 позицій: " + numbers);
    }

    public static <T> void rotateRight(List<T> list, int k) {
        if (list.isEmpty()) {
            return;
        }
        int shift = k % list.size();
        for (int i = 0; i < shift; i++) {
            T last = list.remove(list.size() - 1);
            list.add(0, last);
        }
    }
}
