public class PairWithTargetSum {
    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 6, 10};   // must be sorted
        int target = 14;
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum == target) {
                System.out.println("Pair found: " + nums[left] + " + " + nums[right] + " = " + target);
                return;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println("No pair found with sum " + target);
    }
}
