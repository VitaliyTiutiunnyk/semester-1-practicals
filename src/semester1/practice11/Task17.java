package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task17 {
    public static void run() {
        ArrayList<Integer> numbers = new ArrayList<>(List.of(10, 20, 30, 1, 40, 2));
        System.out.println("Початковий список: " + numbers);

        numbers.remove(1);
        System.out.println("Після видалення елемента з індексом 1: " + numbers);

        numbers.remove(Integer.valueOf(1));
        System.out.println("Після видалення значення елемента 1: " + numbers);

        numbers.remove(Integer.valueOf(2));
        System.out.println("Після видалення значення елемента 2: " + numbers);
    }
}
