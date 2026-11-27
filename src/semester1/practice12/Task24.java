package semester1.practice12;
import java.util.*;
public class Task24 {
    public static void run(){
        List<Integer> a = List.of(1, 4, 7, 12, 20);
        List<Integer> b = List.of(2, 4, 9, 12, 15, 25);
        List<Integer> result = mergeLists(a, b);
        System.out.println("Merged list: " + result);

    }
    public static List<Integer> mergeLists(List<Integer> a, List<Integer> b) {
        List<Integer> result = new ArrayList<>();
        Iterator<Integer> itA = a.iterator();
        Iterator<Integer> itB = b.iterator();
        Integer x = itA.hasNext() ? itA.next() : null;
        Integer y = itB.hasNext() ? itB.next() : null;
        while (x != null || y != null) {
            if (x == null) {
                result.add(y);
                y = itB.hasNext() ? itB.next() : null;
            }
            else if (y == null) {
                result.add(x);
                x = itA.hasNext() ? itA.next() : null;
            }
            else if (x < y) {
                result.add(x);
                x = itA.hasNext() ? itA.next() : null;
            }
            else if (x > y) {
                result.add(y);
                y = itB.hasNext() ? itB.next() : null;
            }
            else {
                result.add(x);
                x = itA.hasNext() ? itA.next() : null;
                y = itB.hasNext() ? itB.next() : null;
            }
        }
        return result;
    }
}
