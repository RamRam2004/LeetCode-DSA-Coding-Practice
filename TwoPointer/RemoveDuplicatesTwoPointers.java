import java.util.Arrays;

public class RemoveDuplicatesTwoPointers {
    public static void main(String[] args) {
        int[] nums = {1, 1, 2, 2, 3};   // sorted
        int slow = 0;
        for (int fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[slow]) {
                nums[++slow] = nums[fast];
            }
        }
        int length = slow + 1;
        System.out.println("Unique count: " + length + ", elements: " + Arrays.toString(Arrays.copyOf(nums, length)));
    }
}
