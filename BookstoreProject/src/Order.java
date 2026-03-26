public class Order {
    private int orderId;
    private String customerName;
    private String shippingAddress;
    private OrderItem head;
    private OrderItem tail;
    private int itemCount;
    private String status;

    public Order(int orderId, String customerName, String shippingAddress) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.shippingAddress = shippingAddress;
        this.head = null;
        this.tail = null;
        this.itemCount = 0;
        this.status = "Pending";
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getStatus() {
        return status;
    }

    public int getItemCount() {
        return itemCount;
    }

    public OrderItem getItems() {
        return head;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void addItem(Book book, int quantity) {
        OrderItem newItem = new OrderItem(book, quantity);
        if (head == null) {
            head = newItem;
            tail = newItem;
        } else {
            tail.setNext(newItem);
            tail = newItem;
        }
        itemCount++;
    }

    public boolean checkAvailability() {
        OrderItem current = head;
        while (current != null) {
            if (current.getQuantity() > current.getBook().getStock()) {
                return false;
            }
            current = current.getNext();
        }
        return true;
    }

    public void reduceStock() {
        OrderItem current = head;
        while (current != null) {
            Book book = current.getBook();
            book.setStock(book.getStock() - current.getQuantity());
            current = current.getNext();
        }
    }

    public void sortItemsByTitle() {
        if (head == null || head.getNext() == null) {
            return;
        }

        OrderItem sorted = null;
        OrderItem current = head;

        while (current != null) {
            OrderItem nextNode = current.getNext();

            if (sorted == null || sorted.getBook().getTitle()
                    .compareToIgnoreCase(current.getBook().getTitle()) > 0) {
                current.setNext(sorted);
                sorted = current;
            } else {
                OrderItem search = sorted;
                while (search.getNext() != null && search.getNext().getBook().getTitle()
                        .compareToIgnoreCase(current.getBook().getTitle()) <= 0) {
                    search = search.getNext();
                }
                current.setNext(search.getNext());
                search.setNext(current);
            }

            current = nextNode;
        }

        head = sorted;
        tail = head;
        while (tail != null && tail.getNext() != null) {
            tail = tail.getNext();
        }
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customerName);
        System.out.println("Address: " + shippingAddress);
        System.out.println("Status: " + status);
        System.out.println("Books:");
        OrderItem current = head;
        while (current != null) {
            System.out.println("  - " + current);
            current = current.getNext();
        }
    }
}