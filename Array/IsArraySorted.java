public class IsArraySorted {
    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 7};
        boolean sorted = true;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < nums[i - 1]) {
                sorted = false;
                break;
            }
        }
        System.out.println("Is sorted in ascending order: " + sorted);
    }
}
