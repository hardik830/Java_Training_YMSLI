public class TestBookCollection {
    public static void main(String[] args) {
        Book[] books = {
            new Book("Java in Depth", "Mehta", 500),
            new Book("Java Basics", "Raj", 300),
            new Book("Spring Boot", "Sharma", 400)
        };

        BookCollection collection = new BookCollection("Rajeev Gupta", books);

        Book testBook = new Book("Java in Depth", "Mehta", 500);
        System.out.println("Has book 'Java in Depth': " + collection.hasBook(testBook));

        collection.sort();
        System.out.println(collection);
    }
}