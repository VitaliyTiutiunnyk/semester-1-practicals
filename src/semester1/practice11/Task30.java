package semester1.practice11;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Task30 {
    public static void run() {
        ArrayList<String> modules = new ArrayList<>(List.of(
                "Core Java", "OOP", "Collections", "Streams", "Multithreading"));

        Iterator<String> it = modules.iterator();
        int totalLength = 0;

        System.out.println("Модулі курсу:");
        while (it.hasNext()) {
            String module = it.next();
            System.out.println("  " + module);
            totalLength += module.length();
        }

        System.out.println("Сумарна кількість символів у назвах: " + totalLength);
    }
}
