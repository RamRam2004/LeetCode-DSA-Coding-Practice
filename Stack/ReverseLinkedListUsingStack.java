import java.util.Stack;

public class ReverseLinkedListUsingStack {
    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);

        Stack<Integer> stack = new Stack<>();
        for (Node cur = head; cur != null; cur = cur.next) stack.push(cur.data);

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
            if (!stack.isEmpty()) result.append(" -> ");
        }
        System.out.println("Reversed list: " + result);
    }
}
