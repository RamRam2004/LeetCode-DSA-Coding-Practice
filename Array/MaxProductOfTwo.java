public class MaxProductOfTwo {
    public static void main(String[] args) {
        int[] nums = {3, 6, -2, 8, -5};
        int maxProduct = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                maxProduct = Math.max(maxProduct, nums[i] * nums[j]);
            }
        }
        System.out.println("Maximum product of two elements: " + maxProduct);
    }
}
