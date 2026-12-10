package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

public class Task1TaskPriorityBoard {
    enum Priority { LOW, MEDIUM, HIGH, CRITICAL }

    public static void main(String[] args) {
        EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);
        for (Priority priority : Priority.values()) {
            board.put(priority, new ArrayList<>());
        }

        addTask(board, Priority.LOW, "Оновити README проєкту");
        addTask(board, Priority.LOW, "Очистити старі логи [DONE]");
        addTask(board, Priority.MEDIUM, "Додати unit-тести для сервісу");
        addTask(board, Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");
        addTask(board, Priority.HIGH, "Оптимізувати SQL-запит");
        addTask(board, Priority.HIGH, "Виправити баг авторизації [DONE]");
        addTask(board, Priority.CRITICAL, "Усунути витік пам'яті на проді");
        addTask(board, Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("================ ДОШКА ПРІОРИТЕТІВ ЗАДАЧ (ENUMMAP + ITERATOR) ================");
        System.out.println("[1. ПОЧАТКОВИЙ СТАН ДОШКИ (ПОРЯДОК ENUM: LOW -> CRITICAL)]:");
        printBoard(board);
        System.out.println("  Загальна кількість задач на дошці: " + totalTasks(board));

        System.out.println();
        System.out.println("[2. ПЕРЕВІРКА ЗАБОРОНИ NULL-КЛЮЧА В ENUMMAP]:");
        System.out.println("  ❌ Спроба виконати board.put(null, ...):");
        try {
            board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("  ⚡ Перехоплено NullPointerException! EnumMap не дозволяє null-ключі (індексація за enum.ordinal()).");
        }

        System.out.println();
        System.out.println("[3. БЕЗПЕЧНЕ ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = removeCompletedTasks(board);
        System.out.println("  Всього очищено виконаних задач: " + removed);

        System.out.println();
        System.out.println("[4. АКТУАЛЬНИЙ СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ]:");
        printBoard(board);
        System.out.println("  Залишилося активних задач: " + totalTasks(board));
        System.out.println("===============================================================================");
    }

    public static void addTask(EnumMap<Priority, ArrayList<String>> board, Priority priority, String task) {
        ArrayList<String> tasks = board.getOrDefault(priority, new ArrayList<>());
        tasks.add(task);
        board.put(priority, tasks);
    }

    public static int getTasksCount(EnumMap<Priority, ArrayList<String>> board, Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removed = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    System.out.println("  🗑️ [" + entry.getKey() + "]" + spaces(entry.getKey())
                            + " Видалено через Iterator.remove(): " + task);
                    it.remove();
                    removed++;
                }
            }
        }
        return removed;
    }

    public static void printBoard(EnumMap<Priority, ArrayList<String>> board) {
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            System.out.println("  [" + entry.getKey() + "]" + spaces(entry.getKey())
                    + " (" + getTasksCount(board, entry.getKey()) + " шт.): " + entry.getValue());
        }
    }

    public static int totalTasks(EnumMap<Priority, ArrayList<String>> board) {
        int total = 0;
        for (Priority priority : Priority.values()) {
            total += getTasksCount(board, priority);
        }
        return total;
    }

    public static String spaces(Priority priority) {
        int n = 8 - priority.name().length();
        String result = "";
        for (int i = 0; i < n; i++) {
            result += " ";
        }
        return result;
    }
}
