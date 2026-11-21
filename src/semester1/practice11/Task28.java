package semester1.practice11;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class Task28 {
    public static void run() {
        List<String> arrayList = new ArrayList<>(List.of("A", "B", "C"));
        List<String> linkedList = new LinkedList<>(List.of("D", "E", "F"));
        List<String> vector = new Vector<>(List.of("G", "H"));

        Stack<String> stack = new Stack<>();
        stack.push("I");
        stack.push("J");

        for (List<String> list : List.of(arrayList, linkedList, vector, stack)) {
            System.out.println("Колекція " + list.getClass().getSimpleName() + ": " + list);
            printElements(list);
            printSummary(list);
            getFirstAndLast(list);
        }
    }

    public static <E> void printElements(Iterable<E> iterable) {
        StringBuilder builder = new StringBuilder("Елементи через Iterator: ");
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            builder.append(it.next()).append(" ");
        }
        System.out.println(builder.toString().trim());
    }

    public static <E> void printSummary(Collection<E> collection) {
        System.out.println("Розмір колекції: " + collection.size()
                + ", чи порожня: " + collection.isEmpty());
    }

    public static <E> E getFirstAndLast(List<E> list) {
        E first = list.get(0);
        E last = list.get(list.size() - 1);
        System.out.println("Перший елемент: " + first + ", останній елемент: " + last);
        return first;
    }
}
