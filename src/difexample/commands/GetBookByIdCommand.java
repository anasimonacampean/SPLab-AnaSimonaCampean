package difexample.commands;

import difexample.models.BookData;
import difexample.services.BooksService;

public class GetBookByIdCommand implements Command<BookData> {
    private final BooksService booksService;
    private final Long id;

    public GetBookByIdCommand(BooksService booksService, Long id) {
        this.booksService = booksService;
        this.id = id;
    }

    @Override
    public BookData execute() {
        return booksService.getBookById(id);
    }
}