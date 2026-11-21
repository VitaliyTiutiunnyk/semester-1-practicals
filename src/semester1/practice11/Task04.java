package semester1.practice11;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task04 {
    public static void run() {
        List<Integer> nums = new ArrayList<>(Arrays.asList(100, 200, 300 , 2314, 231231233, 2135554122));
        System.out.println("Максимальне значення Byte: "+Byte.MAX_VALUE);
        System.out.println("Мінімальне значення Byte: "+Byte.MIN_VALUE);
        System.out.println("Максимальне значення Integer: " + Integer.MAX_VALUE);
        System.out.println("Мінімальне значення Integer: " + Integer.MIN_VALUE);
        System.out.println("Максимальне значення Short: " + Short.MAX_VALUE);
        System.out.println("Мінімальне значення Short: " + Short.MIN_VALUE);
        System.out.println("Максимальне значення Long: " + Long.MAX_VALUE);
        System.out.println("Мінімальне значення Long: " + Long.MIN_VALUE);
        findMinAndMax(nums);

    }
    public static void findMinAndMax(List<Integer> numbers){
        int max = Integer.MIN_VALUE; int min = Integer.MAX_VALUE;
        for (Integer num: numbers) {
            if (num<min){
                min=num;
            }
            if (num>max) max=num;
        }
        System.out.println("Мінімум: "+min);
        System.out.println("Максимум: "+max);
        int number = Integer.MAX_VALUE;
        System.out.println("До переповнення: " + number);
        System.out.println("Після переповнення: " + (number + 1));
        System.out.println(Integer.MAX_VALUE + 1 == Integer.MIN_VALUE);
        if (number < Integer.MAX_VALUE) {
            number++;
        } else {
            System.out.println("Досягнуто максимального значення!");
        }

    }

}
