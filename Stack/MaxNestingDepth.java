import java.util.Stack;

public class MaxNestingDepth {
    public static void main(String[] args) {
        String expression = "((a)(b(c)))";
        Stack<Character> stack = new Stack<>();
        int maxDepth = 0;
        for (char ch : expression.toCharArray()) {
            if (ch == '(') {
                stack.push(ch);
                maxDepth = Math.max(maxDepth, stack.size());
            } else if (ch == ')') {
                stack.pop();
            }
        }
        System.out.println("Maximum nesting depth: " + maxDepth);
    }
}
