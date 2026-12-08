package semester1.practice14;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public class Task05 {
    public static void run(){
        NavigableMap<Integer, String> timeline = new TreeMap<>(Map.of(
                1995, "Java 1.0",
                2004, "Java 5 (Generics)",
                2014, "Java 8 (Lambdas)",
                2018, "Java 11 LTS",
                2021,"Java 17 LTS",
                2023, "Java 21 LTS"
        ));
        System.out.println(timeline.firstKey());
        System.out.println(timeline.lastKey());
        System.out.println(timeline.floorKey(2015));
        System.out.println(timeline.ceilingKey(2015));
        System.out.println(timeline.subMap(2004, true, 2021, true));
    }
}
