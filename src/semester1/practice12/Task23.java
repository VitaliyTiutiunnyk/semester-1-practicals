package semester1.practice12;
import java.util.*;
public class Task23 {
    public static void run(){
        List<String> tags = new ArrayList<>(List.of("oop", "java", "set", "java", "iterator", "oop", "list", "set"));
        System.out.println("Removed: "+removeDuplicatesInPlace(tags));
        System.out.println("New list: "+tags);

    }
    public static int removeDuplicatesInPlace(List<String> list){
        Set<String> seen = new HashSet<>();
        Iterator<String> it = list.iterator();
        int removed=0;
        while (it.hasNext()){
            if (!seen.add(it.next())){
                it.remove();
                removed++;
            }
        }
        return removed;
    }

}
