import java.util.ArrayList;
class Book {
    private String title;
    private String author;
    private String ISBN;

    public Book(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public void displayInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + ISBN);
    }
}

class EBook extends Book {
    private double fileSize;

    public EBook(String title, String author, String ISBN, double fileSize) {
        super(title, author, ISBN);
        this.fileSize = fileSize;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("File Size: " + fileSize + " MB");
    }
}

class PrintedBook extends Book {
    private int numPages;

    public PrintedBook(String title, String author, String ISBN, int numPages) {
        super(title, author, ISBN);
        this.numPages = numPages;
    }

    public int getNumPages() {
        return numPages;
    }

    public void setNumPages(int numPages) {
        this.numPages = numPages;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Pages: " + numPages);
    }
}



class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(String ISBN) {
        books.removeIf(book -> book.getISBN().equals(ISBN));
    }

    public void displayAllBooks() {
        for (Book book : books) {
            book.displayInfo();
            System.out.println("-----------------------------");
        }
    }
}

public class test {
    public static void main(String[] args) {
        Library library = new Library();

        Book ebook = new EBook("Java Book", "Random", "978217910552", 5.6);
        Book printedBook = new PrintedBook("The Java", "Random2", "9762315007", 208);

        library.addBook(ebook);
        library.addBook(printedBook);

        System.out.println("All books in the library:");
        library.displayAllBooks();

        library.removeBook("9762315007");

        System.out.println("Books in the library after removal:");
        library.displayAllBooks();
    }
}
