package Problem3Lab8Hash;
import java.util.HashMap;

public class Library {
    // collection to store the books
    private HashMap<String, Book> books = new HashMap<>();

    public void addBook(String ISBN, String title, String author) {
        if (books.containsKey(ISBN)) {
            System.out.println("error: isbn exists in the library.");
        } else {
            Book b = new Book(ISBN, title, author);
            books.put(ISBN, b);
            System.out.println("confirmation: book added.");
        }
    }

    public void borrowBook(String ISBN) {
        if (books.containsKey(ISBN)) {
            Book b = books.get(ISBN);
            if (b.isBorrowed() == false) {
                b.setBorrowed(true);
                System.out.println("confirmation: book issued.");
            } else {
                System.out.println("error: already borrowed.");
            }
        } else {
            System.out.println("error: isbn not found.");
        }
    }

    public void returnBook(String ISBN) {
        if (books.containsKey(ISBN)) {
            Book b = books.get(ISBN);
            if (b.isBorrowed() == true) {
                b.setBorrowed(false);
                System.out.println("confirmation: book returned.");
            } else {
                System.out.println("error: not borrowed.");
            }
        }
    }

    public boolean isBookBorrowed(String ISBN) {
        if (books.containsKey(ISBN)) {
            return books.get(ISBN).isBorrowed();
        }
        return false;
    }

    public String getBookDetails(String ISBN) {
        if (books.containsKey(ISBN)) {
            return books.get(ISBN).toString();
        }
        return "not found";
    }

    public void listAllBooks() {
        for (Book b : books.values()) {
            System.out.println(b);
        }
    }

    public void listBorrowedBooks() {
        for (Book b : books.values()) {
            if (b.isBorrowed() == true) {
                System.out.println(b);
            }
        }
    }
}