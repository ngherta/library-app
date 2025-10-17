package ngh.library.mapper;

import ngh.library.domain.Book;
import ngh.library.util.Mapper;
import ngh.library.web.dto.BookDto;
import org.springframework.stereotype.Component;

@Component
class BookMapper implements Mapper<Book, BookDto> {
    @Override
    public BookDto map(Book entity) {
        BookDto book = new BookDto();
        book.setId(entity.getId());
        book.setTitle(entity.getTitle());
        book.setAuthor(entity.getAuthor());
        return book;
    }
}
