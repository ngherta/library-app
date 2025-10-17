package ngh.library.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import ngh.library.service.BookService;
import ngh.library.web.command.CreateBookCommand;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
class BookController {

    private final BookService bookService;

    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody CreateBookCommand command) {
        bookService.createBook(command);
        return ResponseEntity.ok().build();
    }
}
