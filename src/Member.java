import java.util.LinkedList;

public class Member {
    String memberName;
    int memberId;
    LinkedList<Book> borrowedBooks;

    public Member(String memberName, int memberId) {
        this.memberName = memberName;
        this.memberId = memberId;
        this.borrowedBooks = new LinkedList<>();
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    public void printBorrowedBooks() {
        System.out.println("Books borrowed by " + this.memberName + ":");
        for (Book book : borrowedBooks) {
            System.out.println("- " + book.title + " by " + book.author.name);
        }
    }
}
