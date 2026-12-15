import java.util.Arrays;

public class SegregateEvenOdd {
    public static void main(String[] args) {
        int[] nums = {12, 17, 70, 15, 22, 65, 45, 21};
        int next = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                int temp = nums[i];
                nums[i] = nums[next];
                nums[next] = temp;
                next++;
            }
        }
        System.out.println("Evens first: " + Arrays.toString(nums));
    }
}
