package Practice_SetMap.LibraryInventory;

public class Main {
    //Task 6 — Library Inventory
    //You receive the following book entries:
    //
    //("Fantasy", "J. Tolkien", "The Hobbit")
    //("Fantasy", "J. Tolkien", "The Lord of the Rings")
    //("Science", "S. Hawking", "A Brief History of Time")
    //("Fantasy", "C. Lewis", "Narnia")
    //("Science", "Carl Sagan", "Cosmos")
    //("History", "Yuval Harari", "Sapiens")
    //Tasks:
    //Build a structure: Genre → Author → Set of books.
    //List all authors in the Fantasy genre.
    //List all books written by S. Hawking, even if there were multiple genres.
    //Count the total number of books in the library.

    public static void main(String[] args) {

        Library library = new Library();

        library.addBook(new Book("Fantasy", "J. Tolkien", "The Hobbit"));
        library.addBook(new Book("Fantasy", "J. Tolkien", "The Lord of the Rings"));
        library.addBook(new Book("Science", "S. Hawking", "A Brief History of Time"));
        library.addBook(new Book("Fantasy", "C. Lewis", "Narnia"));
        library.addBook(new Book("Science", "Carl Sagan", "Cosmos"));
        library.addBook(new Book("History", "Yuval Harari", "Sapiens"));

        System.out.println("Fantasy autors:");
        for (String a : library.getAuthorsByGenre("Fantasy")) {
            System.out.println(" - " + a);
        }

        System.out.println("\nS. Hawking books:");
        for (String title : library.getBooksByAuthor("S. Hawking")) {
            System.out.println(" - " + title);
        }

        System.out.println("\nTotal books number: " + library.getTotalBookCount());
    }
}



