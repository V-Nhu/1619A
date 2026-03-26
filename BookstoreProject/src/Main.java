import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookstoreSystem system = new BookstoreSystem(20);

        int choice;

        do {
            System.out.println("\n=== ONLINE BOOKSTORE SYSTEM ===");
            System.out.println("1. View Inventory");
            System.out.println("2. Create Order");
            System.out.println("3. View Pending Orders");
            System.out.println("4. Process Next Order");
            System.out.println("5. View Processed Orders");
            System.out.println("6. Search Order by ID");
            System.out.println("7. View Action History");
            System.out.println("8. Add Book to Inventory");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a menu number (0-8).");
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    system.displayInventory();
                    break;
                case 2:
                    system.createOrder(sc);
                    break;
                case 3:
                    system.displayPendingOrders();
                    break;
                case 4:
                    system.processNextOrder();
                    break;
                case 5:
                    system.displayProcessedOrders();
                    break;
                case 6:
                    System.out.print("Enter order ID: ");
                    int orderId;
                    try {
                        orderId = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Order ID must be a number (e.g., 1001).");
                        break;
                    }
                    system.searchOrder(orderId);
                    break;
                case 7:
                    system.displayActionHistory();
                    break;
                case 8:
                    system.addBook(sc);
                    break;
                case 0:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}