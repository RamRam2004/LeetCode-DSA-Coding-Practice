public class PowerRecursion {
    static long power(long base, int exp) {
        if (exp == 0) return 1;
        return base * power(base, exp - 1);
    }

    public static void main(String[] args) {
        System.out.println("2^10 = " + power(2, 10));
    }
}
