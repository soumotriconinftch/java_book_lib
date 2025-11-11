import java.util.*;

public class Library {
    private Map<String, LibraryItem> items;

    public Library() {
        items = new HashMap<>();
    }

    public void addItem(LibraryItem item) {
        items.put(item.id, item);
    }

    public LibraryItem findItem(String id) {
        return items.get(id);
    }

    public void displayAvailableItems() {
        System.out.println("Available Items:");
        boolean found = false;
        for (LibraryItem item : items.values()) {
            if (item.isAvailable) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("  (none)");
        }
    }

    public void displayAllItems() {
        System.out.println("All Items:");
        for (LibraryItem item : items.values()) {
            item.displayInfo();
        }
    }
}
