public class Library {

    private final String name;
    private final String location;

    //CONSTRUCTOR
    public Library(String name, String location) {
        this.name = name;
        this.location = location;
    }

    //METHODS
    public void openLibrary() {
        System.out.println("Library \"" + name + "\" at " + location + " is now OPEN!");
    }

    public void closeLibrary() {
        System.out.println("Library \"" + name + "\" at " + location + " is now CLOSED!");
    }
}
