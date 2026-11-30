import java.util.ArrayList;

class Book {
    private String isbn;
    private String title;
    private String author;
    private double price;

    Book(String i, String t, String a, double p) {
        isbn = i;
        title = t;
        author = a;
        price = p;
    }

    public String getIsbn() {
        return isbn;
    }

    public void display() {
        System.out.println(isbn + " " + title + " "
                + author + " " + price);
    }
}

public class CS2P4 {

    static void addBook(ArrayList<Book> books, Book b) {
        for (Book book : books) {
            if (book.getIsbn().equals(b.getIsbn())) {
                System.out.println("Book already exists");
                return;
            }
        }

        books.add(b);
        System.out.println("Book added");
    }

    static void searchBook(ArrayList<Book> books, String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                b.display();
                return;
            }
        }

        System.out.println("Book not found");
    }

    static void removeBook(ArrayList<Book> books, String isbn) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getIsbn().equals(isbn)) {
                books.remove(i);
                System.out.println("Book removed");
                return;
            }
        }

        System.out.println("Book not found");
    }

    static void displayBooks(ArrayList<Book> books) {
        for (Book b : books) {
            b.display();
        }
    }

    public static void main(String[] args) {

        ArrayList<Book> books = new ArrayList<>();

        Book b1 = new Book("B101", "Java", "James", 500);
        Book b2 = new Book("B102", "C++", "Bjarne", 400);
        Book b3 = new Book("B103", "Python", "Guido", 600);

        addBook(books, b1);
        addBook(books, b2);
        addBook(books, b3);

        System.out.println("\nSearching B102:");
        searchBook(books, "B102");

        removeBook(books, "B101");

        System.out.println("\nRemaining Books:");
        displayBooks(books);
    }
}