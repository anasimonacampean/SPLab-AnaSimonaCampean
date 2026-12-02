package difexample.services;

import difexample.models.BookData;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BooksService {

    private final Map<Long, BookData> books = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public BooksService() {
        // Câteva cărți inițiale ca să avem ce vedea la GET /books
        createBook(new BookData(null, "Clean Code", "Robert C. Martin"));
        createBook(new BookData(null, "Design Patterns", "Gang of Four"));
    }

    public List<BookData> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public BookData getBookById(Long id) {
        return books.get(id);
    }

    public BookData createBook(BookData book) {
        long id = idGenerator.getAndIncrement();
        book.setId(id);
        books.put(id, book);
        return book;
    }

    public BookData updateBook(Long id, BookData updatedBook) {
        if (!books.containsKey(id)) {
            return null;
        }
        updatedBook.setId(id);
        books.put(id, updatedBook);
        return updatedBook;
    }

    public boolean deleteBook(Long id) {
        return books.remove(id) != null;
    }
}