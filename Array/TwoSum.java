import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                System.out.println("Indices: " + Arrays.toString(new int[]{seen.get(complement), i}));
                return;
            }
            seen.put(nums[i], i);
        }
        System.out.println("No two numbers add up to " + target);
    }
}
