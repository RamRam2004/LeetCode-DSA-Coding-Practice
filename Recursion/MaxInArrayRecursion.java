public class MaxInArrayRecursion {
    static int max(int[] a, int i) {
        if (i == a.length - 1) return a[i];
        return Math.max(a[i], max(a, i + 1));
    }

    public static void main(String[] args) {
        int[] nums = {3, 9, 2, 7};
        System.out.println("Maximum element: " + max(nums, 0));
    }
}
