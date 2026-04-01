package taskmanagement.management;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class NewCommentDTO {
    @NotBlank
    private String text;
}
