public class ArrayMinElement {
    public static void main(String[] args) {
        int[] nums = {7, 2, 9, -4, 6};
        int min = nums[0];
        for (int num : nums) {
            if (num < min) min = num;
        }
        System.out.println("Minimum element: " + min);
    }
}
