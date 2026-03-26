public class OrderItem {
    private Book book;
    private int quantity;
    private OrderItem next;

    public OrderItem(Book book, int quantity) {
        this.book = book;
        this.quantity = quantity;
        this.next = null;
    }

    public Book getBook() {
        return book;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderItem getNext() {
        return next;
    }

    public void setNext(OrderItem next) {
        this.next = next;
    }

    @Override
    public String toString() {
        double lineTotal = book.getPrice() * quantity;
        return book.getTitle() + " - " + book.getAuthor() + " - $" + String.format("%.2f", book.getPrice())
                + " x " + quantity + " = $" + String.format("%.2f", lineTotal);
    }
}