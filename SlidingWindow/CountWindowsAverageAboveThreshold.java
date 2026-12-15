public class CountWindowsAverageAboveThreshold {
    public static void main(String[] args) {
        int[] nums = {2, 2, 2, 3, 4, 5, 1, 6};
        int k = 3, threshold = 3;
        int sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];
        int count = sum >= k * threshold ? 1 : 0;
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            if (sum >= k * threshold) count++;
        }
        System.out.println("Windows with average >= " + threshold + ": " + count);
    }
}
