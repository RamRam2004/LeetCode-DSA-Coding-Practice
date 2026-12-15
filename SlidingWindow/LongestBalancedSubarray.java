public class LongestBalancedSubarray {
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 0, 1, 1, 0};
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            int zeros = 0, ones = 0;
            for (int j = i; j < nums.length; j++) {
                if (nums[j] == 0) zeros++;
                else ones++;
                if (zeros == ones) best = Math.max(best, j - i + 1);
            }
        }
        System.out.println("Longest subarray with equal 0s and 1s: " + best);
    }
}
