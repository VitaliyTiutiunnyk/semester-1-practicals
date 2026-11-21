package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task13 {
    public static void run() {
        ArrayList<Integer> speeds = new ArrayList<>(List.of(60, 85, 110, 95, 130));
        System.out.println("Початкові швидкості: " + speeds);
        System.out.println("Перший елемент через get(0): " + speeds.get(0));
        System.out.println("Центральний елемент через get(size / 2): " + speeds.get(speeds.size() / 2));
        System.out.println("Останній елемент через get(size - 1): " + speeds.get(speeds.size() - 1));

        for (int i = 0; i < speeds.size(); i++) {
            if (speeds.get(i) > 100) {
                Integer old = speeds.set(i, 100);
                System.out.println("Перевищення на індексі " + i + ": було " + old + ", стало 100");
            }
        }
        System.out.println("Список після обмеження швидкості: " + speeds);
    }
}
