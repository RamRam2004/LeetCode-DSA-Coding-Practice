public class LongestSubarraySumAtMostK {
    public static void main(String[] args) {
        int[] nums = {1, 2, 1, 0, 1, 1, 0};   // non-negative numbers
        int k = 4;
        int left = 0, sum = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > k) {
                sum -= nums[left++];
            }
            best = Math.max(best, right - left + 1);
        }
        System.out.println("Longest subarray with sum at most " + k + ": " + best);
    }
}
