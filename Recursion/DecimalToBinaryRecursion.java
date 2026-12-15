public class DecimalToBinaryRecursion {
    static String toBinary(int n) {
        return n < 2 ? String.valueOf(n) : toBinary(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        System.out.println("13 in binary: " + toBinary(13));
    }
}
