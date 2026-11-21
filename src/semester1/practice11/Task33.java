package semester1.practice11;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Task33 {
    public static void run() {
        List<Integer> source = new ArrayList<>(List.of(7, 12, 5, 8, 21, 30, 3));
        List<Integer> evens = new ArrayList<>();
        List<Integer> odds = new ArrayList<>();

        splitEvenAndOdd(source, evens, odds);
        System.out.println("Початковий список: " + source);
        printStats("Парні числа", evens);
        printStats("Непарні числа", odds);
    }

    public static void splitEvenAndOdd(List<Integer> source, List<Integer> evens, List<Integer> odds) {
        Iterator<Integer> it = source.iterator();
        while (it.hasNext()) {
            Integer number = it.next();
            if (number % 2 == 0) {
                evens.add(number);
            } else {
                odds.add(number);
            }
        }
    }

    private static void printStats(String name, List<Integer> list) {
        int max = Integer.MIN_VALUE;
        for (Integer number : list) {
            if (number > max) {
                max = number;
            }
        }
        System.out.println(name + ": " + list + " | кількість: " + list.size() + ", максимум: " + max);
    }
}
