import java.util.Arrays;

public class MergeSortedInPlace {
    public static void main(String[] args) {
        int[] nums1 = {1, 2, 3, 0, 0, 0};   // first m=3 values are used
        int m = 3;
        int[] nums2 = {2, 5, 6};            // n=3 values
        int n = 3;
        int i = m - 1, j = n - 1, k = m + n - 1;
        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }
        System.out.println("Merged in place: " + Arrays.toString(nums1));
    }
}
