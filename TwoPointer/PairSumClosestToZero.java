import java.util.Arrays;

public class PairSumClosestToZero {
    public static void main(String[] args) {
        int[] nums = {-8, -5, -3, -1, 2, 5, 9, 10};
        Arrays.sort(nums);
        int left = 0, right = nums.length - 1;
        int bestSum = Integer.MAX_VALUE, bestL = 0, bestR = 0;
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (Math.abs(sum) < Math.abs(bestSum)) {
                bestSum = sum;
                bestL = nums[left];
                bestR = nums[right];
            }
            if (sum < 0) left++;
            else right--;
        }
        System.out.println("Pair closest to zero: " + bestL + " + " + bestR + " = " + bestSum);
    }
}
