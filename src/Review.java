public class Review {
    String reviewerName;
    String comment;
    int rating;

    public Review(String reviewerName,String comment,int rating){
        this.reviewerName=reviewerName;
        this.comment=comment;
        this.rating=rating;
    }
    public void PrintReview(){
        System.out.println("reviewerName: "+this.reviewerName);
        System.out.println("comment: "+this.comment);
        System.out.println("rating: "+this.rating);
    }
}
