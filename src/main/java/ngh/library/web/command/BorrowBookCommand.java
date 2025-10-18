package ngh.library.web.command;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BorrowBookCommand {
    @NotNull
    private Long bookId;
    @NotNull
    private Long userId;
}
