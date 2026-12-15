import java.util.Stack;

public class SimplifyUnixPath {
    public static void main(String[] args) {
        String path = "/home//foo/../bar/./baz";
        Stack<String> stack = new Stack<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) continue;
            if (part.equals("..")) {
                if (!stack.isEmpty()) stack.pop();
            } else {
                stack.push(part);
            }
        }
        System.out.println("Simplified path: /" + String.join("/", stack));
    }
}
