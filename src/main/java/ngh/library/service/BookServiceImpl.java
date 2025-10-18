package ngh.library.service;

import lombok.RequiredArgsConstructor;
import ngh.library.domain.Book;
import ngh.library.repository.BookRepository;
import ngh.library.util.Mapper;
import ngh.library.web.command.CreateBookCommand;
import ngh.library.web.dto.BookDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final Mapper<Book, BookDto> mapper;

    @Override
    @Transactional
    public void createBook(CreateBookCommand command) {
        Book book = new Book(command.getTitle(), command.getAuthor());
        bookRepository.save(book);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> findAll() {
        return mapper.mapList(bookRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> findAllAvailable() {
        return mapper.mapList(bookRepository.findAllByBorrowedByUserIsNull());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookDto> findAllByUserId(Long userId) {
        return mapper.mapList(bookRepository.findAllByBorrowedByUserId(userId));
    }
}
