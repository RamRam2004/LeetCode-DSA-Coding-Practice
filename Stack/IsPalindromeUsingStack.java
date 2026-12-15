import java.util.Stack;

public class IsPalindromeUsingStack {
    public static void main(String[] args) {
        String s = "level";
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) stack.push(ch);
        boolean palindrome = true;
        for (int i = 0; i < s.length(); i++) {
            if (stack.pop() != s.charAt(i)) {
                palindrome = false;
                break;
            }
        }
        System.out.println("\"" + s + "\" is a palindrome: " + palindrome);
    }
}
