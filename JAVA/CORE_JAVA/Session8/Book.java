//Add two constructors to `Book` in your 'LibraryRegister' folder: a default constructor that sets title 'Untitled', author 'Unknown', price 0 and `copiesAvailable` 1, and a parameterized constructor taking all five fields, using `this.` for parameters named like the fields. In 'LibraryDesk.java', create 5 books with the parameterized constructor and 1 with the default one. Hint: Once you write any constructor, Java stops supplying a default one, so write both yourself.</p>
public class Book {

    String title;
    String author;
    double price;
    int copiesAvailable;

    Book() {
        title = "Untitled";
        author = "Unknown";
        price = 0;
        copiesAvailable = 1;
    }

    Book(String title, String author, double price, int copiesAvailable) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.copiesAvailable = copiesAvailable;
    }

/*
2.
Add a copy constructor `Book(Book other)` that copies all five fields. In 'LibraryDesk.java', use it to create a second edition of 
your first book, change only the copy's title (add ' - 2nd Edition') and price (add ₹50), and print both books to show that the original 
did not change.
 */

    Book(Book other) {
        this.title = other.title;
        this.author = other.author;
        this.price = other.price;
        this.copiesAvailable = other.copiesAvailable;
    }

    boolean issueBook() {
        return issueBook(1);
    }

    boolean issueBook(int copies) {

        if (copies > 0 && copiesAvailable >= copies) {
            copiesAvailable -= copies;
            return true;
        }

        return false;
    }

    void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: ₹" + price);
        System.out.println("Copies Available: " + copiesAvailable);
        System.out.println("-------------------------");
    }
}
