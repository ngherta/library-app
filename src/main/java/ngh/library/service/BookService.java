package ngh.library.service;

import ngh.library.web.command.CreateBookCommand;
import ngh.library.web.dto.BookDto;

import java.util.List;

public interface BookService {
    void createBook(CreateBookCommand command);

    List<BookDto> findAllByUserId(Long userId);

    void borrow(Long bookId, Long userId);

    void borrow(Long bookId, Long userId);
}
