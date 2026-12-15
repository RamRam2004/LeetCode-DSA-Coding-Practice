public class MissingNumber {
    public static void main(String[] args) {
        int[] nums = {3, 0, 1};   // contains n numbers from the range 0..n
        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        System.out.println("Missing number: " + (expectedSum - actualSum));
    }
}
