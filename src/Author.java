public class Author {
String name;
String nationality;
int birthYear;

public Author(String name,String nationality,int birthYear) {
    this.name = name;
    this.nationality = nationality;
    this.birthYear = birthYear;
}

public void PrintAuthor(){
        System.out.println("name: "+this.name);
        System.out.println("nationality: "+this.nationality);
        System.out.println("birthYear: "+this.birthYear);
    }
}
