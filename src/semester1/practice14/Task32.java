package semester1.practice14;

import java.util.Arrays;
import java.util.HashMap;

public class Task32 {
    public static void run(){
        HashMap<Integer, String> map = new HashMap<>();
        for (int i = 0; i < 50000; i++) {
            map.put(i, "VAL-" + i);
        }

        long start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            map.containsKey(25000 + i);
        }
        long keyTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < 1000; i++) {
            map.containsValue("VAL-" + (25000 + i));
        }
        long valueTime = System.nanoTime() - start;

        System.out.println("containsKey час (мс): " + keyTime / 1000000.0);
        System.out.println("containsValue час (мс): " + valueTime / 1000000.0);

        int[] arr = new int[1000000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }
        int target = 999999;
        int linearSteps = 0;
        for (int i = 0; i < arr.length; i++) {
            linearSteps++;
            if (arr[i] == target) {
                break;
            }
        }
        int binarySteps = 0;
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            binarySteps++;
            int mid = left + (right - left) / 2;
            if (arr[mid] == target) {
                break;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println("Лінійний пошук кроків: " + linearSteps);
        System.out.println("Бінарний пошук кроків: " + binarySteps);
        System.out.println("Arrays.binarySearch: " + Arrays.binarySearch(arr, target));
    }
}
