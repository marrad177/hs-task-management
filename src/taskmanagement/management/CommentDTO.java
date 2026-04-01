package taskmanagement.management;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@Data
@AllArgsConstructor
public class CommentDTO {
    private String id;
    private String task_id;
    private String text;
    private String author;
}
