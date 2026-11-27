package semester1.practice12;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Task22 {
    public static void run(){
        List<Double> sensorReadings = new ArrayList<>(
                List.of(Double.NaN,  -10.0, 20.0, -135.0, 201.0, 213.03,
                        Double.NaN, Double.MIN_VALUE, Double.MAX_VALUE,Double.MIN_NORMAL)
        );
        List<Double> list1 = new ArrayList<>(sensorReadings);
        List<Double> list2 = new ArrayList<>(sensorReadings);


        System.out.println("Iterator removed: " + cleanWithIterator(list1));
        System.out.println("Iterator result: " + list1);
        System.out.println("RemoveIf removed: " + cleanWithRemoveIf(list2));
        System.out.println("RemoveIf result: " + list2);
        System.out.println("Identical results: " + list1.equals(list2));


        double sum = 0;
        for (Double value : list1) {
            sum += value;
        }
        double average = list1.isEmpty() ? 0 : sum / list1.size();
        System.out.println("Average: " + average);

    }
    public static int cleanWithIterator(List<Double> data) {
        Iterator<Double> it = data.iterator();
        int removed = 0;
        while (it.hasNext()) {
            Double value = it.next();
            if (value == null || Double.isNaN(value) || value < 0 || value > 100.0) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }
    public static int cleanWithRemoveIf(List<Double> data) {
        int before = data.size();
        data.removeIf(v -> v == null || Double.isNaN(v) || v < 0 || v > 100.0);
        return before - data.size();
    }
}
