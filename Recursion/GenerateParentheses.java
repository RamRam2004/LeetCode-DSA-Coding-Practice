import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {
    static void generate(String current, int open, int close, int n, List<String> result) {
        if (current.length() == 2 * n) {
            result.add(current);
            return;
        }
        if (open < n) generate(current + "(", open + 1, close, n, result);
        if (close < open) generate(current + ")", open, close + 1, n, result);
    }

    public static void main(String[] args) {
        int n = 3;
        List<String> result = new ArrayList<>();
        generate("", 0, 0, n, result);
        System.out.println("Valid combinations for " + n + " pairs: " + result);
    }
}
