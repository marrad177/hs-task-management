package taskmanagement.management;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AssigneeDTO {
    @NotBlank
    private String assignee;
}
