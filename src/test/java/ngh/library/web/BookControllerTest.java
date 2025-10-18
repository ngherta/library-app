package ngh.library.web;

import ngh.library.service.BookService;
import ngh.library.web.command.CreateBookCommand;
import ngh.library.web.dto.BookDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;

@ExtendWith(MockitoExtension.class)
class BookControllerTest {

    @Mock
    private BookService bookService;

    @InjectMocks
    private BookController controller;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
        objectMapper = new ObjectMapper();
    }

    @Test
    void save_whenValidRequest_returnsOk() throws Exception {
        CreateBookCommand command = new CreateBookCommand();
        command.setTitle("The Pragmatic Programmer");
        command.setAuthor("Andrew Hunt");

        doNothing().when(bookService).createBook(any(CreateBookCommand.class));

        mockMvc.perform(post("/api/book")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(command)))
               .andExpect(status().isOk());

        verify(bookService).createBook(any(CreateBookCommand.class));
    }

    @Test
    void findAll_whenInvoked_returnsListOfBooks() throws Exception {
        BookDto book1 = new BookDto();
        book1.setTitle("Clean Code");
        book1.setAuthor("Robert C. Martin");

        BookDto book2 = new BookDto();
        book2.setTitle("Effective Java");
        book2.setAuthor("Joshua Bloch");

        List<BookDto> books = List.of(book1, book2);
        when(bookService.findAll()).thenReturn(books);

        mockMvc.perform(get("/api/book"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.length()").value(2))
               .andExpect(jsonPath("$[0].title").value("Clean Code"))
               .andExpect(jsonPath("$[1].author").value("Joshua Bloch"));

        verify(bookService).findAll();
    }


    @Test
    void findAllAvailable_whenInvoked_returnsAvailableBooks() throws Exception {
        BookDto bookDto = new BookDto();
        bookDto.setTitle("Refactoring");
        bookDto.setAuthor("Martin Fowler");

        when(bookService.findAllAvailable()).thenReturn(List.of(bookDto));

        mockMvc.perform(get("/api/book/available"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.length()").value(1))
               .andExpect(jsonPath("$[0].title").value("Refactoring"))
               .andExpect(jsonPath("$[0].author").value("Martin Fowler"));

        verify(bookService).findAllAvailable();
    }
}
