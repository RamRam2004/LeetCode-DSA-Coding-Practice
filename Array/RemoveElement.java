import java.util.Arrays;

public class RemoveElement {
    public static void main(String[] args) {
        int[] nums = {3, 2, 2, 3};
        int val = 3;
        int k = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) nums[k++] = nums[i];
        }
        System.out.println("New length: " + k);
        System.out.println("Array without " + val + ": " + Arrays.toString(Arrays.copyOf(nums, k)));
    }
}
