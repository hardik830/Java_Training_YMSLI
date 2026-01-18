public class Book {
    private String bookTitle;
    private String author;
    private String ISBN;
    private int numOfCopies;

    public Book(String bookTitle, String author, String ISBN, int numOfCopies) {
        this.bookTitle = bookTitle;
        this.author = author;
        this.ISBN = ISBN;
        if (numOfCopies >= 0) {
            this.numOfCopies = numOfCopies;
        } else {
            throw new IllegalArgumentException("Number of copies must be non-negative.");
        }
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return ISBN;
    }

    public int getNumOfCopies() {
        return numOfCopies;
    }

    public void setNumOfCopies(int numOfCopies) {
        if (numOfCopies >= 0) {
            this.numOfCopies = numOfCopies;
        } else {
            throw new IllegalArgumentException("Number of copies must be non-negative.");
        }
    }

    public void display() {
        System.out.println(bookTitle + " – " + author + " – " + ISBN + " – " + numOfCopies);
    }
}