public class FibonacciMemoization {
    static long[] memo = new long[91];

    static long fib(int n) {
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];
        return memo[n] = fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        System.out.println("Fibonacci(50): " + fib(50));
    }
}
