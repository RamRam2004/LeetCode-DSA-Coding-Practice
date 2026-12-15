import java.util.Arrays;

public class FirstNegativeInEachWindow {
    public static void main(String[] args) {
        int[] nums = {12, -1, -7, 8, -15, 30, 16, 28};
        int k = 3;
        int[] result = new int[nums.length - k + 1];
        for (int i = 0; i <= nums.length - k; i++) {
            result[i] = 0;
            for (int j = i; j < i + k; j++) {
                if (nums[j] < 0) {
                    result[i] = nums[j];
                    break;
                }
            }
        }
        System.out.println("First negative in each window: " + Arrays.toString(result));
    }
}
