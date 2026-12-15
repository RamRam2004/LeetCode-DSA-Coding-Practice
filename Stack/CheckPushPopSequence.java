import java.util.Stack;

public class CheckPushPopSequence {
    public static void main(String[] args) {
        int[] pushed = {1, 2, 3, 4, 5};
        int[] popped = {4, 5, 3, 2, 1};
        Stack<Integer> stack = new Stack<>();
        int j = 0;
        for (int value : pushed) {
            stack.push(value);
            while (!stack.isEmpty() && j < popped.length && stack.peek() == popped[j]) {
                stack.pop();
                j++;
            }
        }
        System.out.println("Valid push-pop sequence: " + stack.isEmpty());
    }
}
