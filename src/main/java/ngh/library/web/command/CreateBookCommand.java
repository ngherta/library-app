package ngh.library.web.command;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class CreateBookCommand {
    @NotEmpty
    private String title;
    @NotEmpty
    private String author;
}
