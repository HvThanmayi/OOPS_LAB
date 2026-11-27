class Book {
    int bookId;
    String title;
    String author;
    double price;

    static int totalBooks = 0;

    Book(int id, String t, String a, double p) 
    {
        bookId = id;
        title = t;
        author = a;
        price = p;
        totalBooks++;
    }

    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author); 
        System.out.println("Price: Rs." + price);
    }

    static void search(Book[] books, int id) {
        for (Book b : books) {
            if (b.bookId == id) {
                System.out.println("\nBook found:");
                b.display();
                return;
            }
        }
        System.out.println("\nBook not found.");
    }

    static void search(Book[] books, String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                System.out.println("Book found:");
                b.display();
                return;
            }
        }
        System.out.println("Book not found.");
    }

    Book costlierBook(Book other) {
        return price > other.price ? this : other;
    }
}

public class Main2 {
    public static void main(String[] args) {
        System.out.println("Name : H.V.Thanmayi");
        System.out.println("USN: 1WN25CS085");
        Book b1 = new Book(1, "Java", "James", 500);
        Book b2 = new Book(2, "Python", "Guido", 700);
        Book b3 = new Book(3, "C Programming", "Dennis", 400);

        Book[] books = {b1, b2, b3};

        System.out.println("\nAll books:");
        for (Book b : books) {
            b.display();
        }

        System.out.println("\nSearch by ID:");
        Book.search(books, 2);

        System.out.println("\nSearch by title:");
        Book.search(books, "Java");

        System.out.println("\nCostlier book between b1 and b2:");
        b1.costlierBook(b2).display();

        System.out.println("\nTotal books: " + Book.totalBooks);
    }
}