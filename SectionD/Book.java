public class Book {
    private int id;
    private String name;
    private String author;
    private double price;
    private int availableCopies;

    public Book(int id, String name, String author, double price, int availableCopies) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.price = price;
        this.availableCopies = availableCopies;
    }

    public Book(String name, String author, double price, int availableCopies) {
        this(0, name, author, price, availableCopies);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public String toString() {
        return id + " " + name + " " + author + " " + price + " " + availableCopies;
    }
}