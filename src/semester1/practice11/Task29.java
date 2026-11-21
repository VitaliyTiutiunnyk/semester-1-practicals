package semester1.practice11;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;
import java.util.Vector;

public class Task29 {
    public static void run() {
        ArrayList<String> arrayList = new ArrayList<>(List.of("Java", "Python", "C++"));
        System.out.println("ArrayList, елемент за індексом 1: " + arrayList.get(1));

        LinkedList<String> linkedList = new LinkedList<>(List.of("B"));
        linkedList.addFirst("A");
        linkedList.addLast("C");
        System.out.println("LinkedList після addFirst і addLast: " + linkedList);

        Vector<String> vector = new Vector<>();
        vector.addElement("Перший");
        vector.addElement("Другий");
        System.out.println("Vector, елемент за індексом 1: " + vector.elementAt(1));

        Stack<String> stack = new Stack<>();
        stack.push("Книга 1");
        stack.push("Книга 2");
        stack.push("Книга 3");
        System.out.println("Верхня книга у стеку (peek): " + stack.peek());
        while (!stack.isEmpty()) {
            System.out.println("Знято зі стека (pop): " + stack.pop());
        }
    }
}
