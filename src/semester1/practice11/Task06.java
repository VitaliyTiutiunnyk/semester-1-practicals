package semester1.practice11;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task06 {
    public static void run(){
        ArrayList<Integer> temperatures = new ArrayList<>(Arrays.asList(18, 22, null, 15, null, 20));
        try {
            int t = temperatures.get(2);
        } catch (NullPointerException e) {
            System.out.println("Помилка: елемент списку дорівнює null!");
        }
        System.out.println("Сума без null-елементів: "+sumIgnoringNulls(temperatures));

    }
    public static int sumIgnoringNulls(List<Integer> list){
        int sum=0;
        for (Integer elem : list){
            if (elem != null) {
                sum += elem;
            }
        }
        return sum;
    }
}
