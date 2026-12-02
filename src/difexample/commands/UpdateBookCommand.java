package difexample.commands;

import difexample.models.BookData;
import difexample.services.BooksService;

public class UpdateBookCommand implements Command<BookData> {
    private final BooksService booksService;
    private final Long id;
    private final BookData book;

    public UpdateBookCommand(BooksService booksService, Long id, BookData book) {
        this.booksService = booksService;
        this.id = id;
        this.book = book;
    }

    @Override
    public BookData execute() {
        return booksService.updateBook(id, book);
    }
}