public class CountPositiveNegativeZero {
    public static void main(String[] args) {
        int[] nums = {-2, 0, 3, -5, 7};
        int pos = 0, neg = 0, zero = 0;
        for (int num : nums) {
            if (num > 0) pos++;
            else if (num < 0) neg++;
            else zero++;
        }
        System.out.println("Positive: " + pos + ", Negative: " + neg + ", Zero: " + zero);
    }
}
