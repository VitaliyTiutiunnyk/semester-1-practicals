package semester1.practice11;

import java.util.ArrayList;
import java.util.Arrays;

public class Task21 {
    public static void run() {
        manageTaskList();
    }

    public static void manageTaskList() {
        ArrayList<String> tasks = new ArrayList<>();
        System.out.println("1. На початку список порожній: " + tasks.isEmpty());

        tasks.add("Написати код");
        tasks.add("Зробити рев'ю");
        tasks.add("Написати тести");
        tasks.add("Оновити документацію");
        tasks.add("Задеплоїти");
        tasks.add(0, "ТЕРМІНОВО: виправити баг");
        System.out.println("2. Після додавання задач: " + tasks);

        System.out.println("3. Задача з індексом 1: " + tasks.get(1));
        String old = tasks.set(1, "Написати чистий код");
        System.out.println("4. Задачу оновлено: було \"" + old + "\", стало \"Написати чистий код\"");

        System.out.println("5. Чи є задача \"Написати тести\": " + tasks.contains("Написати тести"));

        tasks.remove("Написати тести");
        System.out.println("6. Після видалення задачі за назвою: " + tasks);
        tasks.remove(0);
        System.out.println("7. Після видалення задачі за номером 0: " + tasks);

        System.out.println("8. Залишилось задач: " + tasks.size());
        Object[] exported = tasks.toArray();
        System.out.println("9. Експорт у масив: " + Arrays.toString(exported));

        tasks.clear();
        System.out.println("10. Після clear кількість задач: " + tasks.size()
                + ", список порожній: " + tasks.isEmpty());
    }
}
