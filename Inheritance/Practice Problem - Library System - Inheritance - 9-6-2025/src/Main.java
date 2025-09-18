public class Main {
    public static void main(String[] args) {
        Library library = new Library("City Library", "Downtown");

        EBook ebook_1 = new EBook("Java Programming", "John Smith", 2020, true, 5.2);
        PrintedBook pbook_1 = new PrintedBook("Data Structures", "Alice Johnson", 2018, false, 350);

        library.openLibrary();
        System.out.print("\n");

        ebook_1.displayInfo();
        System.out.print("\n");

        pbook_1.displayInfo();
        System.out.print("\n");

        ebook_1.checkOut();
        System.out.print("\n");

        pbook_1.returnBook();
        System.out.print("\n");

        library.closeLibrary();
    }
}
