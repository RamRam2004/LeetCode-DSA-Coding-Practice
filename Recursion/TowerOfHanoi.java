public class TowerOfHanoi {
    static void solve(int n, char from, char to, char via) {
        if (n == 0) return;
        solve(n - 1, from, via, to);
        System.out.println("Move disk " + n + " from " + from + " to " + to);
        solve(n - 1, via, to, from);
    }

    public static void main(String[] args) {
        solve(3, 'A', 'C', 'B');
    }
}
