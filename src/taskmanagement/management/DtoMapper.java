package taskmanagement.management;

import org.springframework.stereotype.Service;

@Service
public class DtoMapper {
    public TaskDTO mapTaskToDto(Task task) {
        return new TaskDTO(task.getId().toString(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus().toString(),
                task.getAuthor(),
                task.getAssignee(),
                task.getComments().size());
    }

    public CreatedTaskDTO mapCreatedTaskToDto(Task task) {
        return new CreatedTaskDTO(task.getId().toString(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus().toString(),
                task.getAuthor(),
                task.getAssignee());
    }

    public CommentDTO mapCommentToDto(Comment comment) {
        return new CommentDTO(comment.getId().toString(),
                comment.getTaskId().toString(),
                comment.getText(),
                comment.getAuthor());
    }
}
