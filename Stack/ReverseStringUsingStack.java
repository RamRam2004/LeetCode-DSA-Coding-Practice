import java.util.Stack;

public class ReverseStringUsingStack {
    public static void main(String[] args) {
        String text = "stack";
        Stack<Character> stack = new Stack<>();
        for (char ch : text.toCharArray()) {
            stack.push(ch);
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
        System.out.println("Reversed: " + reversed);
    }
}
