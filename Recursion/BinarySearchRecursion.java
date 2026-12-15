public class BinarySearchRecursion {
    static int search(int[] a, int target, int lo, int hi) {
        if (lo > hi) return -1;
        int mid = (lo + hi) / 2;
        if (a[mid] == target) return mid;
        if (a[mid] < target) return search(a, target, mid + 1, hi);
        return search(a, target, lo, mid - 1);
    }

    public static void main(String[] args) {
        int[] nums = {2, 4, 6, 8, 10, 12};
        int target = 10;
        int index = search(nums, target, 0, nums.length - 1);
        System.out.println(index == -1 ? target + " not found" : target + " found at index " + index);
    }
}
