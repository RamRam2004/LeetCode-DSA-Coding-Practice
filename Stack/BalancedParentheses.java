import java.util.Stack;

public class BalancedParentheses {
    public static void main(String[] args) {
        String expression = "{[()()]}";
        Stack<Character> stack = new Stack<>();
        boolean balanced = true;

        for (char ch : expression.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    balanced = false;
                    break;
                }
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[') || (ch == '}' && open != '{')) {
                    balanced = false;
                    break;
                }
            }
        }
        if (!stack.isEmpty()) {
            balanced = false;
        }
        System.out.println("Expression " + expression + " is balanced: " + balanced);
    }
}
