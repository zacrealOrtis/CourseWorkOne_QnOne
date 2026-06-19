

package isaacwandyakaortis.librarydemo;

    import java.time.LocalDate;

public class LibraryDemo {

    public static void main(String[] args) {

        Library library = new Library();

        // Members
        Member m1 = new Member("M001", "Alice");
        Member m2 = new Member("M002", "Bob");

        library.registerMember(m1);
        library.registerMember(m2);

        // Books
        Book b1 = new Book(
                "9781111111111",
                "Java Fundamentals",
                "James Smith");

        Book b2 = new Book(
                "9782222222222",
                "Data Structures",
                "John Brown");

        Book b3 = new Book(
                "9783333333333",
                "Software Engineering",
                "Mary Jones");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        // Before operations
        System.out.println("BEFORE OPERATIONS");
        System.out.println(library);

        // Successful loan
        library.lendBook(
                b1,
                m1,
                LocalDate.now(),
                LocalDate.now().plusDays(14));

        // Successful loan
        library.lendBook(
                b2,
                m2,
                LocalDate.now(),
                LocalDate.now().plusDays(14));

        // Rejected loan (same book already borrowed)
        library.lendBook(
                b1,
                m2,
                LocalDate.now(),
                LocalDate.now().plusDays(14));

        // Return
        library.returnBook(b1);

        // Loan again after return
        library.lendBook(
                b1,
                m2,
                LocalDate.now(),
                LocalDate.now().plusDays(14));

        // After operations
        System.out.println("\nAFTER OPERATIONS");
        System.out.println(library);
    }
}

