package Problem3Lab8Hash;

public class Test {
    public static void main(String[] args) {
        Library lib = new Library();

        lib.addBook("101", "java programming", "juan sin miedo");
        lib.addBook("202", "algorithm basics", "pedro paramo");
        lib.addBook("101", "duplicate", "invalid");

        System.out.println("testing borrow");
        lib.borrowBook("101");

        System.out.println("all library books");
        lib.listAllBooks();

        System.out.println("books out");
        lib.listBorrowedBooks();

        System.out.println("testing return");
        lib.returnBook("101");
    }
}