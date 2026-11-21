package semester1.practice11;

import java.util.ArrayList;
import java.util.List;

public class Task10 {
    public static void run(){
        System.out.println("Послідовність ємностей ArrayList: " + traceArrayListCapacity(100));
    }
    public static List<Integer> traceArrayListCapacity(int elementsCount){
        int size = 0;
        int capacity = 0;
        List<Integer> capacities = new ArrayList<>();
        for (int i=0; i<elementsCount; i++){
            if (capacity == 0) {
                capacity = 10;
                capacities.add(capacity);
            }
            size++;

            if (size>capacity){
                int oldCapacity=capacity;
                capacity= oldCapacity + (oldCapacity >> 1);
                System.out.println("Розширення після додавання " + size + "-го елемента: "
                        + oldCapacity + " -> " + capacity);
                capacities.add(capacity);
            }
        }
return capacities;
    }
}
