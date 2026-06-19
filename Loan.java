
package isaacwandyakaortis.librarydemo;

import java.time.LocalDate;

public class Loan {

    private Member member;
    private Book book;
    private LocalDate borrowDate;
    private LocalDate dueDate;

    public Loan(Member member, Book book,
                LocalDate borrowDate,
                LocalDate dueDate) {

        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    @Override
    public String toString() {
        return "Loan[Book=" + book.getTitle() +
                ", Member=" + member.getName() +
                ", Borrow=" + borrowDate +
                ", Due=" + dueDate + "]";
    }
}
