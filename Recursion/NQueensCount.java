public class NQueensCount {
    static int solve(int row, int n, boolean[] cols, boolean[] diag1, boolean[] diag2) {
        if (row == n) return 1;
        int count = 0;
        for (int c = 0; c < n; c++) {
            if (cols[c] || diag1[row + c] || diag2[row - c + n - 1]) continue;
            cols[c] = diag1[row + c] = diag2[row - c + n - 1] = true;
            count += solve(row + 1, n, cols, diag1, diag2);
            cols[c] = diag1[row + c] = diag2[row - c + n - 1] = false;
        }
        return count;
    }

    public static void main(String[] args) {
        int n = 6;
        int total = solve(0, n, new boolean[n], new boolean[2 * n - 1], new boolean[2 * n - 1]);
        System.out.println("Ways to place " + n + " queens: " + total);
    }
}
