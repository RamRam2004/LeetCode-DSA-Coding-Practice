import java.util.Stack;

public class LargestRectangleInHistogram {
    public static void main(String[] args) {
        int[] h = {2, 1, 5, 6, 2, 3};
        int maxArea = 0;
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i <= h.length; i++) {
            int current = (i == h.length) ? 0 : h[i];
            while (!stack.isEmpty() && h[stack.peek()] >= current) {
                int height = h[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        System.out.println("Largest rectangle area: " + maxArea);
    }
}
