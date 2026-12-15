import java.util.Arrays;

public class QuickSortRecursion {
    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int pivot = a[hi];
        int i = lo;
        for (int j = lo; j < hi; j++) {
            if (a[j] < pivot) {
                int t = a[i];
                a[i++] = a[j];
                a[j] = t;
            }
        }
        int t = a[i];
        a[i] = a[hi];
        a[hi] = t;
        quickSort(a, lo, i - 1);
        quickSort(a, i + 1, hi);
    }

    public static void main(String[] args) {
        int[] nums = {10, 7, 8, 9, 1, 5};
        quickSort(nums, 0, nums.length - 1);
        System.out.println("Sorted: " + Arrays.toString(nums));
    }
}
