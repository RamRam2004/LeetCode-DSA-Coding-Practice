public class StackUsingLinkedList {
    private static class Node {
        int data;
        Node next;
        Node(int data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node head;

    public void push(int value) {
        head = new Node(value, head);
    }

    public int pop() {
        if (isEmpty()) throw new RuntimeException("Stack Underflow");
        int value = head.data;
        head = head.next;
        return value;
    }

    public int peek() {
        if (isEmpty()) throw new RuntimeException("Stack is empty");
        return head.data;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public static void main(String[] args) {
        StackUsingLinkedList stack = new StackUsingLinkedList();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Top: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Top now: " + stack.peek());
    }
}
