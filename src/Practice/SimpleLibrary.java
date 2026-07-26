package Practice;

import java.util.ArrayList;
import java.util.HashMap;

// Define a Book class
class Book {

    private String title;
    private String author;
    private String isbn;

    // Constructor for the Book class
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Getter for ISBN
    public String getIsbn() {
        return isbn;
    }

    // Override toString() method for better output formatting
    @Override
    public String toString() {
        return title + " by " + author + " (ISBN: " + isbn + ")";
    }
}

// Define the SimpleLibrary class to manage the books
public class SimpleLibrary {
    private ArrayList<Book> books = new ArrayList<>(); // List of books
    private HashMap<String, Book> bookMap = new HashMap<>(); // Map of books by ISBN

    // Method to add a book to the library
    public void addBook(Book book) {
        books.add(book); // Add book to list
        bookMap.put(book.getIsbn(), book); // Add book to map by ISBN
    }

    // Method to retrieve a book by its ISBN
    public Book getBookByIsbn(String isbn) {
        return bookMap.get(isbn);
    }

    // Method to list all the books in the library
    public void listBooks() {
        for (Book book : books) {
            System.out.println(book); // Print each book's details
        }
    }

    // Main method
    public static void main(String[] args) {
        // Create a new library instance
        SimpleLibrary library = new SimpleLibrary();

        // Add books to the library
        library.addBook(new Book("1984", "George Orwell", "123456789"));
        library.addBook(new Book("To Kill a Mockingbird", "Harper Lee", "987654321"));

        // List all books in the library
        library.listBooks();

        // Retrieve and print a book by its ISBN
        Book book = library.getBookByIsbn("987654321");
        if (book != null) {
            System.out.println("Retrieved: " + book);
        } else {
            System.out.println("Book not found with ISBN: 987654321");
        }
    }
}
