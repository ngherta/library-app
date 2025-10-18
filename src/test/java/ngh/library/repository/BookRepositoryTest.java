package ngh.library.repository;

import ngh.library.domain.Book;
import ngh.library.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
@Testcontainers
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private UserRepository userRepository;

    private User user;

    @Container
    static PostgreSQLContainer<?> postgresDBContainer = new PostgreSQLContainer<>("postgres:latest")
            .withDatabaseName("stock_service")
            .withUsername("admin")
            .withPassword("password");

    @DynamicPropertySource
    static void setProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", () -> String.format("jdbc:postgresql://%s:%d/%s",
                                                                  postgresDBContainer.getHost(),
                                                                  postgresDBContainer.getFirstMappedPort(),
                                                                  postgresDBContainer.getDatabaseName()));
        registry.add("spring.datasource.username", postgresDBContainer::getUsername);
        registry.add("spring.datasource.password", postgresDBContainer::getPassword);
    }

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
        bookRepository.deleteAll();

        this.user = userRepository.save(new User("admin"));

        Book firstBook = new Book("1984", "George Orwell");
        Book secondBook = new Book("To Kill a Mockingbird", "Harper Lee");
        Book thirdBook = new Book("The Catcher in the Rye", "J.D. Salinger");
        thirdBook.setBorrowedByUser(user);
        bookRepository.saveAll(List.of(firstBook, secondBook, thirdBook));
    }

    @Test
    void findAllByBorrowedByUserIsNull_whenInvoked_returnsExpectedResult() {
        List<Book> result = bookRepository.findAllByBorrowedByUserIsNull();

        assertThat(result).hasSize(2);
    }

    @Test
    void findAllByBorrowedByUserId_whenInvoked_returnsExpectedResult() {
        List<Book> result = bookRepository.findAllByBorrowedByUserId(user.getId());
        assertThat(result).hasSize(1);
    }

    @Test
    void findAllByBorrowedByUserId_whenUnknownUserIdProvided_returnsEmptyResult() {
        List<Book> result = bookRepository.findAllByBorrowedByUserId(-123L);
        assertThat(result).isEmpty();
    }
}