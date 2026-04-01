package taskmanagement.management;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreatedTaskDTO {
    private String id;
    private String title;
    private String description;
    private String status;
    private String author;
    private String assignee;
}
