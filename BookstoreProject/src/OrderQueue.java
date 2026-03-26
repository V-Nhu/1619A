public class OrderQueue {
    private QueueNode front;
    private QueueNode rear;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(Order order) {
        QueueNode newNode = new QueueNode(order);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    public Order dequeue() {
        if (isEmpty()) {
            return null;
        }
        Order removed = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return removed;
    }

    public Order peek() {
        if (isEmpty()) {
            return null;
        }
        return front.data;
    }

    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("No orders in this queue.");
            return;
        }

        QueueNode current = front;
        while (current != null) {
            current.data.displayOrder();
            System.out.println("----------------------");
            current = current.next;
        }
    }

    public Order searchByOrderId(int orderId) {
        QueueNode current = front;
        while (current != null) {
            if (current.data.getOrderId() == orderId) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    private static class QueueNode {
        private Order data;
        private QueueNode next;

        public QueueNode(Order data) {
            this.data = data;
            this.next = null;
        }
    }
}