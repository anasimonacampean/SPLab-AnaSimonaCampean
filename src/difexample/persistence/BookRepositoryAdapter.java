package difexample.persistence;

import difexample.models.BookData;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class BookRepositoryAdapter implements CrudRepository<BookData, Long> {

    private final BookRepository bookRepository;

    public BookRepositoryAdapter(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public BookData save(BookData entity) {
        return bookRepository.save(entity);
    }

    @Override
    public Optional<BookData> findById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public List<BookData> findAll() {
        return bookRepository.findAll();
    }

    @Override
    public boolean existsById(Long id) {
        return bookRepository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }
}