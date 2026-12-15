public class LinearSearch {
    public static void main(String[] args) {
        int[] nums = {4, 7, 1, 9};
        int target = 9;
        int index = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                index = i;
                break;
            }
        }
        System.out.println(index == -1 ? target + " not found" : target + " found at index " + index);
    }
}
