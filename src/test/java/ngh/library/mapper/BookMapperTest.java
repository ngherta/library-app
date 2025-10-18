package ngh.library.mapper;

import ngh.library.domain.Book;
import ngh.library.domain.BookFixture;
import ngh.library.web.dto.BookDto;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BookMapperTest {

    private final BookMapper bookMapper = new BookMapper();

    private final Book book = BookFixture.book();

    @Test
    void map_whenBookIsNotBorrowed_returnExpectedResult() {
        BookDto result = bookMapper.map(book);
        assertThat(result.getId()).isEqualTo(book.getId());
        assertThat(result.getTitle()).isEqualTo(book.getTitle());
        assertThat(result.getAuthor()).isEqualTo(book.getAuthor());
    }
}