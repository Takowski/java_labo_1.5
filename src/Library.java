import java.util.ArrayList;

public class Library {
    public ArrayList<Book> books;
    public ArrayList<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book){
        this.books.add(book);
    }
    public void addMember(Member member){
        this.members.add(member);
    }
    public void printLibraryBooks(){
        for(Book book:books){
            System.out.println("Title: "+book.title);
            System.out.println("Author: "+book.author.name);
            System.out.println("ISBN: "+book.isbn);
        }
    }
        public void printLibraryMembers(){
            for(Member member:members){
                System.out.println("Member Name: "+member.memberName);
                System.out.println("Member ID: "+member.memberId);
            }
        }
}
