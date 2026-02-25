package Practice_SetMap.LibraryInventory2;

import java.util.*;

public class Main {
    public static void main(String[] args) {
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

        //sukuriame triguba map
        //map Genre String>(map Author> ir knygu rinkinys Set<Book> - kad nesikartotu knygos dedame Set) ir sudedame visas musu knygas i biblioteka

        Map<String, Map<String, Set<String>>> library = new HashMap<>();
        addBook(library, "Fantasy", "J. Tolkien", "The Hobbit");
        addBook(library, "Fantasy", "J. Tolkien", "The Lord of the Rings");
        addBook(library, "Science", "S. Hawking", "A Brief History of Time");
        addBook(library, "Fantasy", "C. Lewis", "Narnia");
        addBook(library, "Science", "Carl Sagan", "Cosmos");
        addBook(library, "History", "Yuval Harari", "Sapiens");

        System.out.println(library);

       //sukursime tuscia map su fantasy autoriais, ieskosime pagal genre
        System.out.println("\nAuthors in Fantasy:");
        Map<String, Set<String>> fantasyAuthors = library.get("Fantasy");
        System.out.println(fantasyAuthors.keySet());  // keySet grazina tik autorius fantasy zanre

        //sukursime nauja tuscia lista su hawkingo knygomis
        System.out.println("\nBooks by S. Hawking:");
        List<String> hawkingBooks = new ArrayList<>();

        //einame per per kiekviena irasa(entry) bibliotekoje ir pasiimame autoriu mapa is to zanro
        // ir genreEntry.getValue() grazina vidini map su autoriais ir knygomis pagal zanra
        // entrySet grazina visas Map poras.
        //entry.getKey - zanras, entry.getValue - kitas map su autoriumi ir knygomis
        for (Map.Entry<String, Map<String, Set<String>>> genreEntry : library.entrySet()) {
            Map<String, Set<String>> authors = genreEntry.getValue();
            //tikriname ar siame zanre turime Hawking ir jei taip, imam jo kygas is sio zanro
            if (authors.containsKey("S. Hawking")) { //jei sitas zanras turi hawking
                hawkingBooks.addAll(authors.get("S. Hawking")); //tada idedame jo knygas i knygu rinkini hawkingBooks
            }
        }

        System.out.println(hawkingBooks);

        //skaiciuojame visas knygas
        int totalBooks = 0;
        //einame per visus zanrus
        for (Map<String, Set<String>> authors : library.values()) {
            //einame per visu autoriu knygu sarasus
            for (Set<String> books : authors.values()) {
                //pridedame knygu kieki
                totalBooks += books.size();
            }
        }

        System.out.println("\nTotal number of books:");
        System.out.println(totalBooks);
    }

    //funkcija prideda knyga i triguba mapa. Jei nera zanro, autoriaus ar knygos - sukuria ir ideda
    static void addBook(Map<String, Map<String, Set<String>>> map,
                        String genre, String author, String book) {

        map.putIfAbsent(genre, new HashMap<>()); //jei nera tokio zanro, sukuria tuscia map autoriams
        map.get(genre).putIfAbsent(author, new HashSet<>()); //jei zanre dar nera autoriaus, sukuria jam tuscia knygu set
        map.get(genre).get(author).add(book); //i autoriaus knyfu rinkini ideda knyga
    }
}

