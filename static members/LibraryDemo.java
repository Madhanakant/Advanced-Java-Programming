
class Book {
    String isbn, title, author;
    static int totalBooks;

    static {
        System.out.println("Library System Ready!");
        totalBooks = 0;
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println(isbn + " " + title + " " + author);
    }

    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }
}

public class LibraryDemo {
    public static void main(String[] args) {
        Book b1 = new Book("101", "Java", "James");
        Book b2 = new Book("102", "Python", "Guido");
        Book b3 = new Book("103", "C++", "Bjarne");

        b1.display();
        b2.display();
        b3.display();

        Book.displayTotalBooks();
    }
}
