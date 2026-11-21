package semester1.practice11;

import java.util.ArrayList;

public class Task26 {
    public static void run() {
        demonstrateVarDiamondDanger();
    }

    public static void demonstrateVarDiamondDanger() {
        var unsafeList = new ArrayList<>();
        unsafeList.add(42);
        unsafeList.add("Java");
        unsafeList.add(true);
        System.out.println("Список без вказаного типу (ArrayList<Object>): " + unsafeList);

        try {
            Integer number = (Integer) unsafeList.get(1);
            System.out.println(number);
        } catch (ClassCastException e) {
            System.out.println("Помилка: рядок String не можна привести до Integer");
        }

        var safeList = new ArrayList<Integer>();
        safeList.add(42);
        System.out.println("Виправлений список ArrayList<Integer>: " + safeList);
    }
}
