package semester1.practice11;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Task34 {
    public static void run() {
        List<Integer> list = new ArrayList<>(List.of(5, 12, 7, 20, 15, 3, 18, 25, 9, 30));
        System.out.println("Початковий список: " + list);

        int removed = removeInRange(list, 10, 20);
        System.out.println("Кількість видалених чисел у діапазоні 10..20: " + removed);
        System.out.println("Список після видалення: " + list);
    }

    public static int removeInRange(List<Integer> list, int min, int max) {
        int removed = 0;
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int value = it.next();
            if (value >= min && value <= max) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }
}
