package difexample.controllers;

import difexample.commands.*;
import difexample.models.BookData;
import difexample.services.BooksService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final BooksService booksService;
    private final SynchronousCommandExecutor syncExecutor;
    private final AsynchronousCommandExecutor asyncExecutor;

    public BooksController(BooksService booksService,
                           SynchronousCommandExecutor syncExecutor,
                           AsynchronousCommandExecutor asyncExecutor) {
        this.booksService = booksService;
        this.syncExecutor = syncExecutor;
        this.asyncExecutor = asyncExecutor;
    }

    @GetMapping
    public List<BookData> getAllBooks() {
        return syncExecutor.execute(new GetAllBooksCommand(booksService));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookData> getBookById(@PathVariable Long id) {
        BookData book = syncExecutor.execute(new GetBookByIdCommand(booksService, id));
        if (book == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<Object> createBook(@RequestBody BookData book) {
        String requestId = asyncExecutor.executeAsync(new CreateBookCommand(booksService, book));
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(Collections.singletonMap("requestId", requestId));
    }

    @GetMapping("/requests/{requestId}")
    public ResponseEntity<Object> getRequestStatus(@PathVariable String requestId) {
        Object status = asyncExecutor.getStatus(requestId);
        if (status == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(status);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookData> updateBook(@PathVariable Long id, @RequestBody BookData book) {
        BookData updated = syncExecutor.execute(new UpdateBookCommand(booksService, id, book));
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        boolean deleted = syncExecutor.execute(new DeleteBookCommand(booksService, id));
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}