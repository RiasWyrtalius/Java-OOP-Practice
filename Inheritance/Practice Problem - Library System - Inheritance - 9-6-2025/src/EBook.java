public class EBook extends Book { //SUBCLASS OF BOOK

    private final double fileSize;

    //CONSTRUCTOR
    public EBook(String title, String author, int year, boolean available, double fileSize) {
        super(title, author, year, available);
        this.fileSize = fileSize;
    }

    //METHODS
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("File Size: " + fileSize + " MB");
    }
}