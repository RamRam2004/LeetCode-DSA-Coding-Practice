import java.util.Arrays;

public class TwoSumLessThanK {
    public static void main(String[] args) {
        int[] nums = {34, 23, 1, 24, 75, 33, 54, 8};
        int k = 60;
        Arrays.sort(nums);
        int left = 0, right = nums.length - 1, best = -1;
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum < k) {
                best = Math.max(best, sum);
                left++;
            } else {
                right--;
            }
        }
        System.out.println("Largest pair sum less than " + k + ": " + best);
    }
}
