import java.util.ArrayList;

public class Book {
    String isbn;
    String title;
    Author author;
    ArrayList<Review> reviews;

    public Book(String isbn,String title,Author author){
        this.isbn=isbn;
        this.title=title;
        this.author=author;
        this.reviews=new ArrayList<>();
    }
    public void addReview(Review review){
        reviews.add(review);
    }
    public void printReviews(){
        for (Review review:reviews) {
            System.out.println("Review by: " + review.reviewerName);
            System.out.println("Comment: " + review.comment);
            System.out.println("Rating: " + review.rating);
        }
        }
    public void printBookDetails(){
        System.out.println("ISBN: "+this.isbn);
        System.out.println("Title: "+this.title);
        System.out.println("Author: "+this.author.name);
    }
}
