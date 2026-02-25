package Practice_SetMap.LibraryInventory;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Library {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    // Visi fantastikos žanro autoriai
    public Set<String> getAuthorsByGenre(String genre) {
        Set<String> authors = new HashSet<>();

        for (Book b : books) {
            if (b.getGenre().equalsIgnoreCase(genre)) {
                authors.add(b.getAuthor());
            }
        }

        return authors;
    }

    // Visos autoriaus knygos
    public Set<String> getBooksByAuthor(String author) {
        Set<String> result = new HashSet<>();

        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                result.add(b.getTitle());
            }
        }

        return result;
    }

    // Bendras knygų skaičius
    public int getTotalBookCount() {
        return books.size();
    }


}
