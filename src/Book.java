public class Book extends LibraryItem implements Borrowable {
    private String author;
    private String borrowedBy; // userId who borrowed, null if available

    public Book(String id, String title, boolean isAvailable, String author) {
        super(id, title, isAvailable);
        this.author = author;
        this.borrowedBy = null;
    }

    @Override
    public void displayInfo() {
        System.out.println("Book ID: " + id);
        System.out.println("Title  : " + title);
        System.out.println("Author : " + author);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        if (!isAvailable && borrowedBy != null) {
            System.out.println("Borrowed by: " + borrowedBy);
        }
        System.out.println("---------------------------");
    }

    @Override
    public void borrowItem(String userId) throws BookNotAvailableException {
        if (!isAvailable) {
            throw new BookNotAvailableException("Book " + id + " is currently not available.");
        }
        // mark as borrowed
        isAvailable = false;
        borrowedBy = userId;
        System.out.println(userId + " successfully borrowed book " + id);
    }

    @Override
    public void returnItem(String userId) throws InvalidReturnException {
        if (isAvailable) {
            // Already available (not borrowed), treat as invalid return attempt
            throw new InvalidReturnException("Book " + id + " is not currently borrowed.");
        }
        if (borrowedBy == null || !borrowedBy.equals(userId)) {
            throw new InvalidReturnException("User " + userId + " cannot return book " + id + " (borrowed by " + borrowedBy + ").");
        }
        // successful return
        isAvailable = true;
        borrowedBy = null;
        System.out.println(userId + " successfully returned book " + id);
    }
}
