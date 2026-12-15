public class ArrayMaxElement {
    public static void main(String[] args) {
        int[] nums = {3, 17, 5, 42, 8};
        int max = nums[0];
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        System.out.println("Maximum element: " + max);
    }
}
