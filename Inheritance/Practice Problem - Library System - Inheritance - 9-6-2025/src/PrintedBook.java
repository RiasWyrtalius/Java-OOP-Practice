public class PrintedBook extends Book { //SUBCLASS OF BOOK

    private final int pages;

    //CONSTRUCTOR
    public PrintedBook(String title, String author, int year, boolean available, int pages) {
        super(title, author, year, available);
        this.pages = pages;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Pages: " + pages);
    }
}
