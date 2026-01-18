public class Book {
    private int id;
    private String isbn;
    private String title;
    private String author;
    private double price;
    private int quantity;

    public Book(int id2, String isbn, String title, String author, double price, int quantity2) {
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.price = price;
        this.quantity = quantity;
    }

    public Book(String title2, String author2, String isbn2, int count) {
        //TODO Auto-generated constructor stub
    }

    public int getId() {
        return id;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getTitle() {
        return title;
    }

    public void display() {
        System.out.println("ID: " + id + ", ISBN: " + isbn + ", Title: " + title + ", Author: " + author + ", Price: " + price + ", Quantity: " + quantity);
    }

    public int getNumOfCopies() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getNumOfCopies'");
    }

    public void setNumOfCopies(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setNumOfCopies'");
    }
}