package ngh.library.util;

import lombok.RequiredArgsConstructor;
import ngh.library.domain.Book;
import ngh.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Profile("!test")
public class DataLoader implements CommandLineRunner {

    private final BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (bookRepository.count() < 1) {
            Book firstBook = new Book("1984", "George Orwell");
            Book secondBook = new Book("To Kill a Mockingbird", "Harper Lee");
            Book thirdBook = new Book("The Catcher in the Rye", "J.D. Salinger");
            Book fourthBook = new Book("The Hobbit", "J.R.R. Tolkien");
            Book fifthBook = new Book("Pride and Prejudice", "Jane Austen");

            bookRepository.saveAll(List.of(firstBook, secondBook, thirdBook, fourthBook, fifthBook));
        }
    }
}