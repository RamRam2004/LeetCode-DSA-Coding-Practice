import java.util.Arrays;

public class PartitionAroundPivot {
    public static void main(String[] args) {
        int[] nums = {9, 4, 7, 2, 8, 1};
        int pivot = 5;
        int left = 0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right] < pivot) {
                int t = nums[left];
                nums[left++] = nums[right];
                nums[right] = t;
            }
        }
        System.out.println("Partitioned around " + pivot + ": " + Arrays.toString(nums));
    }
}
