import java.util.Arrays;
import java.util.Comparator;

public class BookCollection {
    private String ownerName;
    private Book[] books;

    public BookCollection(String ownerName, Book[] books) {
        this.ownerName = ownerName;
        this.books = books;
    }

    public boolean hasBook(Book b) {
        for (Book book : books) {
            if (book != null && book.equals(b)) {
                return true;
            }
        }
        return false;
    }

    public void sort() {
        Arrays.sort(books, new Comparator<Book>() {
            @Override
            public int compare(Book b1, Book b2) {
                if (b1 == null && b2 == null) return 0;
                if (b1 == null) return 1;
                if (b2 == null) return -1;
                int titleCompare = b1.getTitle().compareTo(b2.getTitle());
                if (titleCompare != 0) return titleCompare;
                return b1.getAuthor().compareTo(b2.getAuthor());
            }
        });
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Owner: ").append(ownerName).append("\n");
        sb.append("Books:\n");
        for (Book book : books) {
            if (book != null) {
                sb.append(book.toString()).append("\n");
            }
        }
        return sb.toString();
    }
}