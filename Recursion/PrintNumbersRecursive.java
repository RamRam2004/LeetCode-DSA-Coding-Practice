public class PrintNumbersRecursive {
    static void printUpTo(int n) {
        if (n == 0) return;
        printUpTo(n - 1);
        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        printUpTo(5);
        System.out.println();
    }
}
