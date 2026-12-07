package difexample.services;

import difexample.models.BookData;
import difexample.persistence.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BooksService {

    private final CrudRepository<BookData, Long> bookRepository;

    public BooksService(CrudRepository<BookData, Long> bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookData> getAllBooks() {
        return bookRepository.findAll();
    }

    public BookData getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public BookData createBook(BookData book) {
        book.setId(null);
        return bookRepository.save(book);
    }

    public BookData updateBook(Long id, BookData updatedBook) {
        if (!bookRepository.existsById(id)) {
            return null;
        }
        updatedBook.setId(id);
        return bookRepository.save(updatedBook);
    }

    public boolean deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }
        bookRepository.deleteById(id);
        return true;
    }
}