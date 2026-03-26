public class ActionStack {
    private StackNode top;

    public boolean isEmpty() {
        return top == null;
    }

    public void push(String action) {
        StackNode newNode = new StackNode(action);
        newNode.next = top;
        top = newNode;
    }

    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String value = top.data;
        top = top.next;
        return value;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }

    public void displayStack() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }

        StackNode current = top;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    private static class StackNode {
        private String data;
        private StackNode next;

        public StackNode(String data) {
            this.data = data;
            this.next = null;
        }
    }
}