public class BookApp {
    public static void main(String[] args) {
        BookManager manager = new BookManager();
        manager.loadBooks("books.txt");

        System.out.println("Loaded books:");
        manager.displayBooks();

        System.out.println("\nSearching for book with ID 121:");
        Book book = manager.searchBook(121);
        if (book != null) {
            book.display();
        } else {
            System.out.println("Book not found.");
        }

        System.out.println("\nSelling 3 copies of A234:");
        try {
            manager.sellBook("A234", 3);
        } catch (NotSufficientBookException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nPurchasing 5 copies of S234:");
        manager.purchaseBook("S234", 5);

        System.out.println("\nUpdated books:");
        manager.displayBooks();
    }
}