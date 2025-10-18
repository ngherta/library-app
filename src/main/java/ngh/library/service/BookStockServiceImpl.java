package ngh.library.service;

import lombok.RequiredArgsConstructor;
import ngh.library.domain.Book;
import ngh.library.repository.BookRepository;
import ngh.library.repository.UserRepository;
import ngh.library.util.BusinessRuntimeException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
class BookStockServiceImpl implements BookStockService {
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public void borrow(Long bookId, Long userId) {
        Book book = bookRepository.findById(bookId)
                                  .orElseThrow(() -> new BusinessRuntimeException("Book not found with ID: " + bookId));
        assertThatNotBorrowed(book);

        userRepository.findById(userId)
                      .ifPresentOrElse(book::setBorrowedByUser,
                                       () -> {
                                           throw new BusinessRuntimeException("User not found with ID: " + userId);
                                       });
    }

    private void assertThatNotBorrowed(Book book) {
        if (book.isBorrowed()) {
            throw new BusinessRuntimeException("Book is already borrowed");
        }
    }

    @Override
    @Transactional
    public void restore(Long bookId) {
        bookRepository.findById(bookId)
                      .ifPresentOrElse(Book::restore,
                                       () -> {
                                           throw new BusinessRuntimeException("Book not found with ID: " + bookId);
                                       });
    }
}
