package ngh.library.web.command;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RestoreBookCommand {
    @NotNull
    private Long bookId;
}
