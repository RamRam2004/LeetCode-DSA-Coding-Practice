import java.util.Stack;

public class ReverseStackRecursive {
    static void reverse(Stack<Integer> stack) {
        if (stack.isEmpty()) return;
        int top = stack.pop();
        reverse(stack);
        insertAtBottom(stack, top);
    }

    static void insertAtBottom(Stack<Integer> stack, int item) {
        if (stack.isEmpty()) {
            stack.push(item);
            return;
        }
        int top = stack.pop();
        insertAtBottom(stack, item);
        stack.push(top);
    }

    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        for (int i = 1; i <= 4; i++) stack.push(i);
        System.out.println("Before reversing (bottom to top): " + stack);
        reverse(stack);
        System.out.println("After reversing (bottom to top): " + stack);
    }
}
