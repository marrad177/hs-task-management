package taskmanagement.management;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import taskmanagement.auth.Account;

@Entity
@Table(name = "comments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NonNull
    private Long taskId;
    @NotBlank
    private String text;
    @NotBlank
    private String author;

    public Comment(Long taskId, String text, String author) {
        this.taskId = taskId;
        this.text = text;
        this.author = author;
    }
}
