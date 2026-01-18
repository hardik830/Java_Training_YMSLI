import java.util.LinkedList;

public class BookManager {
    private LinkedList<Book> books;

    public BookManager() {
        books = new LinkedList<>();
    }

    public void loadBooks(String filename) {
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length == 5) {
                    int id = Integer.parseInt(parts[0]);
                    String isbn = parts[1];
                    String title = parts[2];
                    String author = parts[3];
                    double price = Double.parseDouble(parts[4]);
                    int quantity = 10; // default quantity
                    books.add(new Book(id, isbn, title, author, price, quantity));
                }
            }
        } catch (java.io.IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public Book searchBook(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public void sellBook(String isbn, int noOfCopies) throws NotSufficientBookException {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                if (book.getQuantity() >= noOfCopies) {
                    book.setQuantity(book.getQuantity() - noOfCopies);
                    System.out.println("Sold " + noOfCopies + " copies of " + book.getTitle());
                } else {
                    throw new NotSufficientBookException("Not enough stock for " + book.getTitle());
                }
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }

    public void purchaseBook(String isbn, int noOfCopies) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                book.setQuantity(book.getQuantity() + noOfCopies);
                System.out.println("Purchased " + noOfCopies + " copies of " + book.getTitle());
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }

    public void displayBooks() {
        for (Book book : books) {
            book.display();
        }
    }
}