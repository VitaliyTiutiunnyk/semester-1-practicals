package semester1.practice11;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Task39 {
    private static final int COUNT = 20_000;

    public static void run() {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        long start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) {
            arrayList.add(0, i);
        }
        long arrayInsert = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) {
            linkedList.add(0, i);
        }
        long linkedInsert = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) {
            arrayList.get(arrayList.size() / 2);
        }
        long arrayGet = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) {
            linkedList.get(linkedList.size() / 2);
        }
        long linkedGet = System.nanoTime() - start;

        System.out.println("Вставка " + COUNT + " елементів на початок списку:");
        System.out.println("ArrayList витратив: " + arrayInsert / 1_000_000 + " мс");
        System.out.println("LinkedList витратив: " + linkedInsert / 1_000_000 + " мс");

        System.out.println("Читання " + COUNT + " елементів із середини списку:");
        System.out.println("ArrayList витратив: " + arrayGet / 1_000_000 + " мс");
        System.out.println("LinkedList витратив: " + linkedGet / 1_000_000 + " мс");
    }
}
