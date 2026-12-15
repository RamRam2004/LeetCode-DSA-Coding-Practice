public class SecondSmallest {
    public static void main(String[] args) {
        int[] nums = {5, 3, 8, 1, 9, 1};
        int smallest = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int num : nums) {
            if (num < smallest) {
                second = smallest;
                smallest = num;
            } else if (num > smallest && num < second) {
                second = num;
            }
        }
        System.out.println(second == Integer.MAX_VALUE ? "No second smallest element" : "Second smallest: " + second);
    }
}
