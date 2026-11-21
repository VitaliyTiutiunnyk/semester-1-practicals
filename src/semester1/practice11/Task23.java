package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task23 {
    public static void run() {
        List<String> listA = new ArrayList<>(List.of("Іван", "Марія", "Олег", "Анна", "Петро"));
        List<String> listB = new ArrayList<>(List.of("Марія", "Петро", "Софія", "Олег"));

        System.out.println("Склали іспит з Java: " + listA);
        System.out.println("Склали іспит з баз даних: " + listB);
        System.out.println("Склали обидва іспити: " + intersection(listA, listB));
        System.out.println("Склали лише Java: " + onlyFirst(listA, listB));
    }

    public static List<String> intersection(List<String> listA, List<String> listB) {
        List<String> result = new ArrayList<>();
        for (String student : listA) {
            if (listB.contains(student)) {
                result.add(student);
            }
        }
        return result;
    }

    public static List<String> onlyFirst(List<String> listA, List<String> listB) {
        List<String> result = new ArrayList<>(listA);
        result.removeAll(listB);
        return result;
    }
}
