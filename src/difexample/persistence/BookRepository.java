package difexample.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import difexample.models.BookData;

@Repository
public interface BookRepository extends JpaRepository<BookData, Long> {
}