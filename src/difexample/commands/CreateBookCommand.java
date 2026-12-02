package difexample.commands;

import difexample.models.BookData;
import difexample.services.BooksService;

public class CreateBookCommand implements Command<BookData> {
    private final BooksService booksService;
    private final BookData book;

    public CreateBookCommand(BooksService booksService, BookData book) {
        this.booksService = booksService;
        this.book = book;
    }

    @Override
    public BookData execute() {
        return booksService.createBook(book);
    }
}