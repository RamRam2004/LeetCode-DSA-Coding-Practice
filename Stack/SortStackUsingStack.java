import java.util.Stack;

public class SortStackUsingStack {
    public static void main(String[] args) {
        int[] values = {34, 3, 31, 98, 92, 23};
        Stack<Integer> input = new Stack<>();
        for (int v : values) input.push(v);
        Stack<Integer> sorted = new Stack<>();
        while (!input.isEmpty()) {
            int tmp = input.pop();
            while (!sorted.isEmpty() && sorted.peek() > tmp) {
                input.push(sorted.pop());
            }
            sorted.push(tmp);
        }
        StringBuilder result = new StringBuilder();
        while (!sorted.isEmpty()) {
            result.insert(0, sorted.pop() + " ");
        }
        System.out.println("Sorted ascending: " + result.toString().trim());
    }
}
