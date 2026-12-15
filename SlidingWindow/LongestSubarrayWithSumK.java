public class LongestSubarrayWithSumK {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 7, 5};   // non-negative numbers
        int k = 12;
        int left = 0, sum = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > k && left <= right) {
                sum -= nums[left++];
            }
            if (sum == k) {
                best = Math.max(best, right - left + 1);
            }
        }
        System.out.println("Longest subarray with sum " + k + ": " + best);
    }
}
