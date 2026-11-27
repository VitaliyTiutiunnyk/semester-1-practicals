package semester1.practice12;
import java.util.*;
public class Task17 {
    public static void run() {
        List<String> planetsList = new ArrayList<>(List.of(
                "Меркурій", "Венера", "Земля", "Марс", "Юпітер",
                "Сатурн", "Уран", "Нептун"

        ));
        Set<String> planetsSet = new HashSet<>(planetsList);
        printViaIterator(planetsList, "ArrayList:");
        printViaIterator(planetsSet, "HashSet:");
        Set<String> linkedHashSet = new LinkedHashSet<>(planetsList);
        printViaIterator(linkedHashSet, "LinkedHashSet:");
        Set<String> treeSet = new TreeSet<>(planetsList);
        printViaIterator(treeSet, "TreeSet:");
    }

    public static <T> void printViaIterator(Iterable<T> collection, String title) {
        System.out.println("\n"+title);
        Iterator<T> it = collection.iterator();
        int index = 1;
        while (it.hasNext()) {
            System.out.println(index + ". " + it.next());
            index++;
        }




    }
}