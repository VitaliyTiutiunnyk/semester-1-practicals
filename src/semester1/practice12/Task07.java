package semester1.practice12;

import java.util.Set;
import java.util.TreeSet;

public class Task07 {
    public static void run(){
        TreeSet<Double> temperatures = new TreeSet<>(Set.of(-4.5, 0.0, 12.3, 18.7, 22.1, 25.0, 31.4, 36.6, 40.2, 15.5));
        System.out.println(temperatures.first());
        System.out.println(temperatures.last());
        System.out.println(temperatures.headSet(20.0));
        System.out.println(temperatures.tailSet(25.0));
        System.out.println(temperatures.subSet(15.0, 32.0));
        System.out.println(temperatures.ceiling(20.0)+" "+temperatures.floor(20.0));
    }
}
