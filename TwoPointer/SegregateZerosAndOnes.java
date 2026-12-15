import java.util.Arrays;

public class SegregateZerosAndOnes {
    public static void main(String[] args) {
        int[] nums = {0, 1, 1, 0, 1, 0, 0, 1};
        int left = 0, right = nums.length - 1;
        while (left < right) {
            if (nums[left] == 0) {
                left++;
            } else if (nums[right] == 1) {
                right--;
            } else {
                nums[left] = 0;
                nums[right] = 1;
                left++;
                right--;
            }
        }
        System.out.println("Zeros first: " + Arrays.toString(nums));
    }
}
