package ngh.library.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ngh.library.service.BookService;
import ngh.library.web.command.CreateBookCommand;
import ngh.library.web.dto.BookDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
class BookController {

    private final BookService bookService;

    @Operation(
            summary = "Save book",
            description = "Saves a new book in store"
    )
    @ApiResponses(
            @ApiResponse(responseCode = "200", description = "Book created successfully")
    )
    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody CreateBookCommand command) {
        bookService.createBook(command);
        return ResponseEntity.ok().build();
    }

    @Operation(
            summary = "Get all books",
            description = "Fetches all existing books from store"
    )
    @ApiResponses(
            @ApiResponse(responseCode = "200", description = "Books provided successfully")
    )
    @GetMapping
    public ResponseEntity<List<BookDto>> findAll() {
        return ResponseEntity.ok(bookService.findAll());
    }

    @Operation(
            summary = "Get available books",
            description = "Fetches all available books from store"
    )
    @ApiResponses(
            @ApiResponse(responseCode = "200", description = "Books provided successfully")
    )
    @GetMapping("/available")
    public ResponseEntity<List<BookDto>> findAllAvailable() {
        return ResponseEntity.ok(bookService.findAllAvailable());
    }

    @Operation(
            summary = "Get user books",
            description = "Fetches all user books from store"
    )
    @ApiResponses(
            @ApiResponse(responseCode = "200", description = "Books provided successfully")
    )
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookDto>> findAllByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(bookService.findAllByUserId(userId));
    }
}
