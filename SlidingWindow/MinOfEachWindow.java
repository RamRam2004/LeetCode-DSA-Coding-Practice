import java.util.Arrays;

public class MinOfEachWindow {
    public static void main(String[] args) {
        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        int[] result = new int[nums.length - k + 1];
        for (int i = 0; i <= nums.length - k; i++) {
            int min = nums[i];
            for (int j = i + 1; j < i + k; j++) {
                min = Math.min(min, nums[j]);
            }
            result[i] = min;
        }
        System.out.println("Minimum of each window: " + Arrays.toString(result));
    }
}
