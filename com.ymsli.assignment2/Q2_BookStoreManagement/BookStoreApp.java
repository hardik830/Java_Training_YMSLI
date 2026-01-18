public class BookStoreApp {
    public static void main(String[] args) {
        BookStore store = new BookStore();

        // Add sample books
        store.addBook(new Book("Java Programming", "John Doe", "1234567890", 10));
        store.addBook(new Book("Python Basics", "Jane Smith", "0987654321", 5));

        System.out.println("Initial inventory:");
        store.display();

        // Order existing book
        store.order("1234567890", 5);
        System.out.println("After ordering existing book:");
        store.display();

        // Sell book
        store.sell("Java Programming", 3);
        System.out.println("After selling:");
        store.display();

        // Order new book (will prompt for title and author)
        store.order("1111111111", 2);
        System.out.println("After ordering new book:");
        store.display();
    }
}