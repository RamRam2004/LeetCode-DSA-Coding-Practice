import java.util.Stack;

public class EvaluatePostfix {
    public static void main(String[] args) {
        String[] tokens = "2 3 1 * + 9 -".split(" ");
        Stack<Integer> stack = new Stack<>();
        for (String token : tokens) {
            switch (token) {
                case "+": stack.push(stack.pop() + stack.pop()); break;
                case "-": { int b = stack.pop(), a = stack.pop(); stack.push(a - b); break; }
                case "*": stack.push(stack.pop() * stack.pop()); break;
                case "/": { int b = stack.pop(), a = stack.pop(); stack.push(a / b); break; }
                default: stack.push(Integer.parseInt(token));
            }
        }
        System.out.println("Postfix result: " + stack.pop());
    }
}
