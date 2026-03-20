import java.util.ArrayList;
import java.util.LinkedList;

public class LibraryMain {
    public static void main(String[] args) {
        Library library = new Library();

        Author author1 = new Author("Victor Hugo", "Francaise", 1802);
        Author author2 = new Author("George Orwell", "Britannique", 1903);
        Author author3 = new Author("Jane Austen", "Britannique", 1775);
        Author author4 = new Author("Albert Camus", "Francaise", 1913);
        Author author5 = new Author("Jules Verne", "Francaise", 1828);
        Author author6 = new Author("Fyodor Dostoevsky", "Russe", 1821);
        Author author7 = new Author("Alexandre Dumas", "Francaise", 1802);

        Book book1 = new Book("978-1", "Les Miserables", author1);
        Book book2 = new Book("978-2", "1984", author2);
        Book book3 = new Book("978-3", "Pride and Prejudice", author3);
        Book book4 = new Book("978-4", "L'Etranger", author4);
        Book book5 = new Book("978-5", "Voyage au centre de la Terre", author5);
        Book book6 = new Book("978-6", "Le Comte de Monte-Cristo", author7);
        Book book7 = new Book("978-7", "Crime and Punishment", author6);
        Book book8 = new Book("978-8", "Animal Farm", author2);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);
        library.addBook(book6);
        library.addBook(book7);
        library.addBook(book8);


        book1.addReview(new Review("Amine", "Tres emouvant", 5));
        book1.addReview(new Review("Lea", "Long mais excellent", 4));
        book2.addReview(new Review("Sara", "Roman marquant", 5));
        book3.addReview(new Review("Noah", "Tres elegant", 4));
        book4.addReview(new Review("Imane", "Court et puissant", 5));
        book5.addReview(new Review("Hugo", "Aventure classique", 4));
        book7.addReview(new Review("Nina", "Intense et psychologique", 5));
        book8.addReview(new Review("Omar", "Simple mais profond", 4));

        Member member1 = new Member("Yasmine", 1001);
        Member member2 = new Member("Rayan", 1002);

        library.addMember(member1);
        library.addMember(member2);

        member1.borrowBook(book1);
        member1.borrowBook(book2);
        member1.borrowBook(book5);
        member2.borrowBook(book3);
        member2.borrowBook(book4);

        LinkedList<ArrayList<Book>> groupesDeLivres = new LinkedList<>();

        ArrayList<Book> groupeClassiquesFrancais = new ArrayList<>();
        groupeClassiquesFrancais.add(book1);
        groupeClassiquesFrancais.add(book4);
        groupeClassiquesFrancais.add(book5);
        groupeClassiquesFrancais.add(book6);

        ArrayList<Book> groupeClassiquesAnglais = new ArrayList<>();
        groupeClassiquesAnglais.add(book2);
        groupeClassiquesAnglais.add(book3);
        groupeClassiquesAnglais.add(book8);

        ArrayList<Book> groupeRomansRusses = new ArrayList<>();
        groupeRomansRusses.add(book7);

        groupesDeLivres.add(groupeClassiquesFrancais);
        groupesDeLivres.add(groupeClassiquesAnglais);
        groupesDeLivres.add(groupeRomansRusses);

        System.out.println("=== LIVRES DE LA BIBLIOTHEQUE ===");
        library.printLibraryBooks();

        System.out.println("\n=== MEMBRES ===");
        library.printLibraryMembers();

        System.out.println("\n=== DETAILS ET CRITIQUES DES LIVRES ===");
        for (Book book : library.books) {
            book.printBookDetails();
            book.printReviews();
            System.out.println();
        }

        System.out.println("=== LIVRES EMPRUNTES ===");
        for (Member member: library.members) {
            member.printBorrowedBooks();
        }

        System.out.println("\n=== LINKEDLIST D'ARRAYLIST DE BOOK ===");
        int indexGroupe = 1;
        for (ArrayList<Book> groupe : groupesDeLivres) {
            System.out.println("Groupe " + indexGroupe + " :");
            for (Book livre : groupe) {
                System.out.println("- " + livre.title + " (" + livre.author.name + ")");
            }
            indexGroupe++;
        }
    }
}
