import java.util.Arrays;

public class CountPairsLessThanTarget {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5};   // sorted
        int target = 6;
        int left = 0, right = nums.length - 1, count = 0;
        while (left < right) {
            if (nums[left] + nums[right] < target) {
                count += right - left;
                left++;
            } else {
                right--;
            }
        }
        System.out.println("Pairs with sum less than " + target + ": " + count);
    }
}
