package semester1.practice12;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task09 {
    public static void run(){
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> b = new HashSet<>(List.of(4, 5, 6, 7, 8));
        System.out.println("Об'єднання: " + SetMathUtils.union(a, b));
        System.out.println("Перетин: " + SetMathUtils.intersection(a, b));
        System.out.println("Різниця: " + SetMathUtils.difference(a, b));
        System.out.println("Симетрична різниця: " + SetMathUtils.symmetricDifference(a, b));
        System.out.println("Перевірка вихідних множин");
        System.out.println("A: "+a);
        System.out.println("B: "+b);

    }
}
class SetMathUtils{
    public static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }
    public static <T> Set<T> intersection(Set<T> a, Set<T> b){
        Set<T> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }
    public static <T> Set<T> difference(Set<T> a, Set<T> b){
        Set<T> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }
    public static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b){
        Set<T> result = union(a, b);
        Set<T> common = intersection(a, b);
        result.removeAll(common);
        return result;
    }
}
