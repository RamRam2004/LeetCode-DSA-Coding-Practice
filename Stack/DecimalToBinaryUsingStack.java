import java.util.Stack;

public class DecimalToBinaryUsingStack {
    public static void main(String[] args) {
        int n = 13;
        Stack<Integer> stack = new Stack<>();
        int num = n;
        while (num > 0) {
            stack.push(num % 2);
            num /= 2;
        }
        StringBuilder binary = new StringBuilder();
        while (!stack.isEmpty()) {
            binary.append(stack.pop());
        }
        System.out.println(n + " in binary: " + (binary.length() == 0 ? "0" : binary));
    }
}
