package semester1.practice11;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class Task31 {
    public static void run() {
        ArrayList<Integer> data = new ArrayList<>(List.of(15, -3, 42, -10, 8, -1, 25));
        System.out.println("Початковий список: " + data);

        try {
            for (Integer x : data) {
                if (x < 0) {
                    data.remove(x);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Помилка: ConcurrentModificationException — список змінено під час обходу");
        }
        System.out.println("Стан списку після помилки: " + data);

        removeNegativesWithIterator(data);
        System.out.println("Після безпечного видалення через Iterator: " + data);
    }

    public static void removeNegativesWithIterator(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() < 0) {
                it.remove();
            }
        }
    }
}
