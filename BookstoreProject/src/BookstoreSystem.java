import java.util.Scanner;

public class BookstoreSystem {
    private Book[] inventory;
    private int bookCount;

    private OrderQueue pendingOrders;
    private OrderQueue processedOrders;
    private ActionStack actionHistory;

    private int nextOrderId = 1001;

    public BookstoreSystem(int maxBooks) {
        inventory = new Book[maxBooks];
        bookCount = 0;
        pendingOrders = new OrderQueue();
        processedOrders = new OrderQueue();
        actionHistory = new ActionStack();
        seedBooks();
    }

    private void seedBooks() {
        addBookToInventory(new Book("001", "Clean Code", "Robert C. Martin", 39.99, 10));
        addBookToInventory(new Book("002", "Design Patterns", "Erich Gamma", 45.50, 8));
        addBookToInventory(new Book("003", "Refactoring", "Martin Fowler", 42.00, 5));
        addBookToInventory(new Book("004", "The Pragmatic Programmer", "Andrew Hunt", 37.25, 7));
        addBookToInventory(new Book("005", "Effective Java", "Joshua Bloch", 41.75, 12));
        addBookToInventory(new Book("006", "The Clean Coder", "Robert C. Martin", 34.99, 9));
    }

    public void addBookToInventory(Book book) {
        if (bookCount < inventory.length) {
            inventory[bookCount++] = book;
        } else {
            System.out.println("Inventory is full. Cannot add more books.");
        }
    }

    public void displayInventory() {
        System.out.println("=== Inventory ===");
        for (int i = 0; i < bookCount; i++) {
            System.out.println(inventory[i]);
        }
    }

    public Book findBookByCode(String code) {
        for (int i = 0; i < bookCount; i++) {
            if (inventory[i].getCode().equalsIgnoreCase(code)) {
                return inventory[i];
            }
        }
        return null;
    }

    public void createOrder(Scanner sc) {
        System.out.print("Customer name: ");
        String customerName = sc.nextLine();

        System.out.print("Shipping address: ");
        String shippingAddress = sc.nextLine();

        Order order = new Order(nextOrderId++, customerName, shippingAddress);

        while (true) {
            displayInventory();
            System.out.print("Enter book code (or 0 to finish): ");
            String code = sc.nextLine();

            if (code.equals("0")) {
                break;
            }

            Book book = findBookByCode(code);
            if (book == null) {
                System.out.println("Book code not found. Please try again.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity;
            try {
                quantity = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Quantity must be a whole number.");
                continue;
            }

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
                continue;
            }

            order.addItem(book, quantity);
        }

        if (order.getItemCount() == 0) {
            System.out.println("Order is empty. Add at least one book.");
            return;
        }

        order.sortItemsByTitle();
        pendingOrders.enqueue(order);
        actionHistory.push("Created order #" + order.getOrderId());
        System.out.println("Order added to pending queue.");
    }

    public void processNextOrder() {
        Order order = pendingOrders.dequeue();

        if (order == null) {
            System.out.println("No pending orders.");
            return;
        }

        if (!order.checkAvailability()) {
            order.setStatus("Rejected - Insufficient stock");
            processedOrders.enqueue(order);
            actionHistory.push("Rejected order #" + order.getOrderId());
            System.out.println("Order rejected due to insufficient stock.");
            return;
        }

        order.sortItemsByTitle();
        order.reduceStock();
        order.setStatus("Processed");
        processedOrders.enqueue(order);

        actionHistory.push("Processed order #" + order.getOrderId());
        System.out.println("Order processed successfully.");
    }

    public void searchOrder(int orderId) {
        Order order = pendingOrders.searchByOrderId(orderId);

        if (order != null) {
            System.out.println("Found in pending queue:");
            order.displayOrder();
            return;
        }

        order = processedOrders.searchByOrderId(orderId);

        if (order != null) {
            System.out.println("Found in processed queue:");
            order.displayOrder();
            return;
        }

        System.out.println("Order not found.");
    }

    public void displayPendingOrders() {
        System.out.println("=== Pending Orders ===");
        pendingOrders.displayQueue();
    }

    public void displayProcessedOrders() {
        System.out.println("=== Processed Orders ===");
        processedOrders.displayQueue();
    }

    public void displayActionHistory() {
        System.out.println("=== Action History Stack ===");
        actionHistory.displayStack();
    }

    public void addBook(Scanner sc) {
        System.out.print("Book code: ");
        String code = sc.nextLine().trim();
        if (code.isEmpty()) {
            System.out.println("Book code cannot be empty.");
            return;
        }
        if (findBookByCode(code) != null) {
            System.out.println("A book with this code already exists.");
            return;
        }

        System.out.print("Title: ");
        String title = sc.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        System.out.print("Author: ");
        String author = sc.nextLine().trim();
        if (author.isEmpty()) {
            System.out.println("Author cannot be empty.");
            return;
        }

        System.out.print("Price: $");
        double price;
        try {
            price = Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Price must be a valid number.");
            return;
        }
        if (price < 0) {
            System.out.println("Price cannot be negative.");
            return;
        }

        System.out.print("Stock: ");
        int stock;
        try {
            stock = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Stock must be a whole number.");
            return;
        }
        if (stock < 0) {
            System.out.println("Stock cannot be negative.");
            return;
        }

        addBookToInventory(new Book(code, title, author, price, stock));
        actionHistory.push("Added book " + code + " - " + title);
        System.out.println("Book added successfully.");
    }
}