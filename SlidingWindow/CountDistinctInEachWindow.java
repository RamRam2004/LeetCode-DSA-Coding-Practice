import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class CountDistinctInEachWindow {
    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;
        Map<Integer, Integer> counts = new HashMap<>();
        int[] result = new int[nums.length - k + 1];
        for (int i = 0; i < nums.length; i++) {
            counts.merge(nums[i], 1, Integer::sum);
            if (i >= k) {
                int old = nums[i - k];
                counts.merge(old, -1, Integer::sum);
                if (counts.get(old) == 0) counts.remove(old);
            }
            if (i >= k - 1) result[i - k + 1] = counts.size();
        }
        System.out.println("Distinct count per window: " + Arrays.toString(result));
    }
}
