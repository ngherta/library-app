package ngh.library.repository;

import ngh.library.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findAllByBorrowedByUserId(long userId);

    List<Book> findAllByBorrowedByUserIsNull();
}
