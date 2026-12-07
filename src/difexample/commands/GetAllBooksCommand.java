package difexample.commands;

import difexample.models.BookData;
import difexample.services.BooksService;
import java.util.List;

public class GetAllBooksCommand implements Command<List<BookData>> {
    private final BooksService booksService;

    public GetAllBooksCommand(BooksService booksService) {
        this.booksService = booksService;
    }

    @Override
    public List<BookData> execute() {
        return booksService.getAllBooks();
    }
}