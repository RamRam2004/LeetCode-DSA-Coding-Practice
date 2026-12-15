public class CountEvenOdd {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6};
        int even = 0, odd = 0;
        for (int num : nums) {
            if (num % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Even count: " + even + ", Odd count: " + odd);
    }
}
