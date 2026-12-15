import java.util.Arrays;

public class ResizingArrayStack {
    private int[] data = new int[2];
    private int size = 0;

    public void push(int value) {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[size++] = value;
    }

    public int pop() {
        if (size == 0) throw new RuntimeException("Stack Underflow");
        int value = data[--size];
        if (size > 0 && size == data.length / 4) {
            data = Arrays.copyOf(data, data.length / 2);
        }
        return value;
    }

    public static void main(String[] args) {
        ResizingArrayStack stack = new ResizingArrayStack();
        for (int i = 1; i <= 5; i++) stack.push(i * 10);
        System.out.println("Popped: " + stack.pop());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Current capacity: " + stack.data.length);
    }
}
