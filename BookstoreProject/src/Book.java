public class Book {
    private String code;
    private String title;
    private String author;
    private double price;
    private int stock;

    public Book(String code, String title, String author, double price, int stock) {
        this.code = code;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return code + " | " + title + " | " + author + " | Price: $" + String.format("%.2f", price)
                + " | Stock: " + stock;
    }
}