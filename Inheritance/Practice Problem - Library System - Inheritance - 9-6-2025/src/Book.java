public class Book {
    private final String title;
    private final String author;
    private final int year;
    private boolean available;

    // CONSTRUCTORS
    public Book(String title, String author, int year, boolean available) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = available;
    }

    //METHODS
    public void displayInfo() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Year: " + year);
        System.out.println("Available: " + available);
    }

    public void checkOut() {
        if (!available) {
            System.out.println(title + " is already checked out!");
        } else {
            available = false;
            System.out.println("Checking out: " + title);
            System.out.println(title + " has been checked out!");
        }
    }

    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("Returning: " + title);
            System.out.println(title + " has been returned!");
        } else {
            System.out.println(title + " was not returned!");
        }
    }
}
