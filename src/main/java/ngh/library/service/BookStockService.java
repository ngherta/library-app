package ngh.library.service;

public interface BookStockService {
    void borrow(Long bookId, Long userId);

    void restore(Long bookId);
}
