package semester1.practice14;

import java.util.HashMap;
import java.util.Map;

public class Task25 {
    public static void run(){
        int[] nums = new int[5000];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = i + 1;
        }
        int target = nums[4998] + nums[4999];
        int[] opsNaive = new int[1];
        int[] resultNaive = twoSumNaive(nums, target, opsNaive);
        System.out.println("Naive індекси: " + resultNaive[0] + ", " + resultNaive[1]);
        System.out.println("Naive операцій: " + opsNaive[0]);
        int[] opsFast = new int[1];
        int[] resultFast = twoSumFast(nums, target, opsFast);
        System.out.println("Fast індекси: " + resultFast[0] + ", " + resultFast[1]);
        System.out.println("Fast операцій: " + opsFast[0]);
    }
    public static int[] twoSumNaive(int[] nums, int target, int[] ops) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                ops[0]++;
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{-1, -1};
    }
    public static int[] twoSumFast(int[] nums, int target, int[] ops) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            ops[0]++;
            int need = target - nums[i];
            if (map.containsKey(need)) {
                return new int[]{map.get(need), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }
}
