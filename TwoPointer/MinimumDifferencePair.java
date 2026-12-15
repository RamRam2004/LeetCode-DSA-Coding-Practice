public class MinimumDifferencePair {
    public static void main(String[] args) {
        int[] nums = {1, 5, 9, 12, 15};   // sorted
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length - 1; i++) {
            minDiff = Math.min(minDiff, nums[i + 1] - nums[i]);
        }
        System.out.println("Minimum difference between adjacent elements: " + minDiff);
    }
}
