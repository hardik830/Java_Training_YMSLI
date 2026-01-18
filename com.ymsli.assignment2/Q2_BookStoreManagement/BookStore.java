import java.util.Scanner;

public class BookStore {
    private Book[] books = new Book[10];
    private int count = 0;
    private Scanner scanner = new Scanner(System.in);

    public void sell(String title, int count) {
        for (int i = 0; i < this.count; i++) {
            if (books[i].getTitle().equals(title)) {
                if (books[i].getNumOfCopies() >= count) {
                    books[i].setNumOfCopies(books[i].getNumOfCopies() - count);
                    System.out.println("Sold " + count + " copies of " + title);
                } else {
                    System.out.println("Not enough stock.");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    public void order(String isbn, int count) {
        for (int i = 0; i < this.count; i++) {
            if (books[i].getIsbn().equals(isbn)) {
                books[i].setNumOfCopies(books[i].getNumOfCopies() + count);
                System.out.println("Ordered " + count + " copies of existing book.");
                return;
            }
        }
        if (this.count < 10) {
            System.out.print("Enter title: ");
            String title = scanner.nextLine();
            System.out.print("Enter author: ");
            String author = scanner.nextLine();
            books[this.count] = new Book(title, author, isbn, count);
            this.count++;
            System.out.println("New book added.");
        } else {
            System.out.println("Bookstore is full.");
        }
    }

    public void display() {
        for (int i = 0; i < count; i++) {
            books[i].display();
        }
    }

    // Method to add sample books for testing
    public void addBook(Book book) {
        if (count < 10) {
            books[count] = book;
            count++;
        }
    }
}