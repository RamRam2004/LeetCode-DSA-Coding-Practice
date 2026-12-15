import java.util.Arrays;

public class ReverseArrayRecursion {
    static void reverse(int[] a, int left, int right) {
        if (left >= right) return;
        int t = a[left];
        a[left] = a[right];
        a[right] = t;
        reverse(a, left + 1, right - 1);
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4};
        reverse(nums, 0, nums.length - 1);
        System.out.println("Reversed: " + Arrays.toString(nums));
    }
}
