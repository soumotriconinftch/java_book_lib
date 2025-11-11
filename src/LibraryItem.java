public abstract class LibraryItem {
    protected String id;
    protected String title;
    protected boolean isAvailable = false; // default false

    // Constructor
    public LibraryItem(String id, String title, boolean isAvailable) {
        this.id = id;
        this.title = title;
        this.isAvailable = isAvailable;
    }

    // Abstract display method
    public abstract void displayInfo();
}
