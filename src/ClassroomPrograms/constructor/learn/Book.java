package ClassroomPrograms.constructor.learn;

public class Book {
    String tile;
    String author;
            double price;

    public Book(String tile,String author,double price)
    {
this.tile=tile;
this.author=author;
this.price=price;
    }

    void displayBookDetails()
    {
        System.out.println("Book Title is  : " +tile);
        System.out.println("Book Author is  : " +author);
        System.out.println("Book price is  : " +price);
    }

    public static void main(String[] args) {

        Book book=new Book("Harry Potter","K.J.Rowling", 500.89);
        book.displayBookDetails();

    }
}
