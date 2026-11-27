package semester1.practice12;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Task20 {
    public static void run(){
        List<String> stations = new ArrayList<>(List.of("Вокзальна", "Університет", "Театральна", "Хрещатик", "Арсенальна"));
        ListIterator<String> lit = stations.listIterator();
        System.out.println("Train is moving forward:");
        while (lit.hasNext()){
            System.out.println(lit.previousIndex()+2+" Station: "+lit.next());

        }
        System.out.println("\nTrain is moving backward:");

        while (lit.hasPrevious()){
            System.out.println(lit.nextIndex()+" Station: " + lit.previous());
        }
        System.out.println("\nTrain has arrived at the final station!");
    }
}
