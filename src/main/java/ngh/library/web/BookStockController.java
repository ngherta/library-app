package ngh.library.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ngh.library.service.BookStockService;
import ngh.library.web.command.BorrowBookCommand;
import ngh.library.web.command.RestoreBookCommand;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book/stock")
@RequiredArgsConstructor
class BookStockController {

    private final BookStockService bookStockService;

    @Operation(
            summary = "Borrow a book",
            description = "Allows a user to borrow a book by providing the book ID and user ID."
    )
    @ApiResponse(responseCode = "200", description = "Book borrowed successfully")
    @ApiResponse(responseCode = "400", description = "Invalid request data")
    @PutMapping("/borrow")
    public ResponseEntity<Void> borrow(@Valid @RequestBody BorrowBookCommand command) {
        bookStockService.borrow(command.getBookId(), command.getUserId());
        return ResponseEntity.ok().build();
    }

    @PutMapping("/return")
    @Operation(
            summary = "Return a borrowed book",
            description = "Marks a borrowed book as returned. The request must include the book ID of the returned item."
    )
    @ApiResponse(responseCode = "200", description = "Book returned successfully")
    @ApiResponse(responseCode = "400", description = "Invalid request data")
    public ResponseEntity<Void> restore(@Valid @RequestBody RestoreBookCommand command) {
        bookStockService.restore(command.getBookId());
        return ResponseEntity.ok().build();
    }
}
