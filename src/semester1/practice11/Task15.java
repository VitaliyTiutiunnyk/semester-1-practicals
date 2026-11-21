package semester1.practice11;

import java.util.ArrayList;

public class Task15 {
    public static void run() {
        ArrayList<String> logs = new ArrayList<>(500);
        System.out.println("Створено список із початковою ємністю 500 елементів");

        for (int i = 1; i <= 10; i++) {
            logs.add("log-" + i);
        }
        System.out.println("Кількість доданих логів: " + logs.size());

        logs.ensureCapacity(1000);
        System.out.println("Після ensureCapacity(1000) місце гарантовано під 1000 елементів");

        logs.trimToSize();
        System.out.println("Після trimToSize() зайвий хвіст обрізано, розмір: " + logs.size());

        System.out.println("Вміст списку: " + logs);
    }
}
