public class SubarrayCountWithSumK {
    static int atMost(int[] nums, int k) {
        int left = 0, sum = 0, count = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > k) {
                sum -= nums[left++];
            }
            count += right - left + 1;
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1};   // non-negative numbers
        int k = 2;
        System.out.println("Subarrays with sum exactly " + k + ": " + (atMost(nums, k) - atMost(nums, k - 1)));
    }
}
