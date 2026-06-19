
package isaacwandyakaortis.librarydemo;

    import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Library {
    
    private final List<Book> books;
    private final List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public Book searchBookByTitle(String title) {

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }

        return null;
    }

    // Requirement (c)
    public boolean lendBook(Book book,
                            Member member,
                            LocalDate borrowDate,
                            LocalDate dueDate) {

        if (!book.isAvailable()) {
            System.out.println(
                "Loan rejected: '" +
                book.getTitle() +
                "' is already on loan."
            );
            return false;
        }

        Loan loan = new Loan(
                member,
                book,
                borrowDate,
                dueDate);

        member.addLoan(loan);
        book.setAvailable(false);

        System.out.println(
                "Book lent successfully: "
                + book.getTitle());

        return true;
    }

    // Requirement (c)
    public boolean returnBook(Book book) {

        if (book.isAvailable()) {
            System.out.println(
                "Return rejected: Book is not on loan.");
            return false;
        }

        for (Member member : members) {

            Loan foundLoan = null;

            for (Loan loan : member.getLoans()) {

                if (loan.getBook().equals(book)) {
                    foundLoan = loan;
                    break;
                }
            }

            if (foundLoan != null) {
                member.removeLoan(foundLoan);
                book.setAvailable(true);

                System.out.println(
                    "Book returned successfully: "
                    + book.getTitle());

                return true;
            }
        }

        return false;
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("\n===== LIBRARY =====\n");

        sb.append("\nBooks:\n");
        for (Book b : books) {
            sb.append(b).append("\n");
        }

        sb.append("\nMembers:\n");
        for (Member m : members) {
            sb.append(m).append("\n");
        }

        return sb.toString();
    }
}
