package ngh.library.service;

import ngh.library.domain.Book;
import ngh.library.domain.BookFixture;
import ngh.library.domain.User;
import ngh.library.domain.UserFixture;
import ngh.library.repository.BookRepository;
import ngh.library.repository.UserRepository;
import ngh.library.util.BusinessRuntimeException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookStockServiceImplTest {

    @Mock
    private BookRepository bookRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private BookStockServiceImpl service;

    private final User user = UserFixture.defaultUser();
    private final Book book = BookFixture.book();

    @Test
    void borrow_whenInvoked_setsBorrowByUser() {
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));
        when(userRepository.findById(user.getId())).thenReturn(Optional.of(user));

        service.borrow(book.getId(), user.getId());
        assertThat(book.getBorrowedByUser()).contains(user);
    }

    @Test
    void borrow_whenBookIsAlreadyBorrowed_throwsException() {
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));
        book.setBorrowedByUser(user);

        assertThatThrownBy(() -> service.borrow(book.getId(), user.getId()))
                .isInstanceOf(BusinessRuntimeException.class);
    }

    @Test
    void borrow_whenBookIsNotFound_throwsException() {
        when(bookRepository.findById(book.getId())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.borrow(book.getId(), user.getId()))
                .isInstanceOf(BusinessRuntimeException.class);
    }

    @Test
    void borrow_whenUserIsNotFound_throwsException() {
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));
        when(userRepository.findById(user.getId())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.borrow(book.getId(), user.getId()))
                .isInstanceOf(BusinessRuntimeException.class);
    }

    @Test
    void restore_whenInvoked_removesBorrowedByUser() {
        when(bookRepository.findById(book.getId())).thenReturn(Optional.of(book));
        book.setBorrowedByUser(user);

        service.restore(book.getId());
        assertThat(book.getBorrowedByUser()).isEmpty();
    }

    @Test
    void restore_whenBookIsNotFound_throwsException() {
        when(bookRepository.findById(book.getId())).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.restore(book.getId()))
                .isInstanceOf(BusinessRuntimeException.class);
    }
}