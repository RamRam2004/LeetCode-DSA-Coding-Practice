import java.util.Stack;

public class ReverseWordsUsingStack {
    public static void main(String[] args) {
        String sentence = "Stack is fun";
        Stack<String> stack = new Stack<>();
        for (String word : sentence.split(" ")) stack.push(word);
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
            if (!stack.isEmpty()) result.append(" ");
        }
        System.out.println("Reversed words: " + result);
    }
}
