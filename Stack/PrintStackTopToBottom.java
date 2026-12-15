import java.util.Stack;

public class PrintStackTopToBottom {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("first");
        stack.push("second");
        stack.push("third");
        System.out.println("Stack from top to bottom:");
        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.println("  " + stack.get(i));
        }
    }
}
