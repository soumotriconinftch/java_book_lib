public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Create books
        Book b1 = new Book("B101", "Java Programming", true, "James Gosling");
        Book b2 = new Book("B102", "Data Structures", true, "Mark Allen");
        Book b3 = new Book("B103", "Operating Systems", true, "Galvin");

        // Add to library
        library.addItem(b1);
        library.addItem(b2);
        library.addItem(b3);

        System.out.println("----- Initial State -----");
        library.displayAllItems();

        System.out.println("----- Borrowing B101 by user1 -----");
        try {
            b1.borrowItem("user1");
        } catch (BookNotAvailableException e) {
            System.out.println("Error borrowing: " + e.getMessage());
        }

        System.out.println("----- Trying to borrow B101 again by user2 (should fail) -----");
        try {
            b1.borrowItem("user2");
        } catch (BookNotAvailableException e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("----- Returning B101 by wrong user (user2) (should fail) -----");
        try {
            b1.returnItem("user2");
        } catch (InvalidReturnException e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("----- Correctly returning B101 by user1 -----");
        try {
            b1.returnItem("user1");
        } catch (InvalidReturnException e) {
            System.out.println("Error returning: " + e.getMessage());
        }

        System.out.println("----- Final Available Items -----");
        library.displayAvailableItems();
    }
}
