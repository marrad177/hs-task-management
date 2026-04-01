package taskmanagement.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import taskmanagement.management.*;

import java.util.List;
import java.util.Optional;

@RestController
@Validated
public class TasksController {
    private final TasksService tasksService;

    public TasksController(TasksService tasksService) {
        this.tasksService = tasksService;
    }

    @GetMapping("/api/tasks")
    @ResponseBody
    public ResponseEntity<List<TaskDTO>> getAllTasks(@RequestParam(value = "author") Optional<String> author,
                                                     @RequestParam(value = "assignee") Optional<String> assignee) {
        if(author.isPresent() && assignee.isPresent()) {
            return ResponseEntity.ok(tasksService.getTasksByAuthorAndAssignee(author.get(), assignee.get()));
        } else if(author.isPresent()) {
            return ResponseEntity.ok(tasksService.getTasksByAuthor(author.get()));
        } else if(assignee.isPresent()) {
            return ResponseEntity.ok(tasksService.getTasksByAssignee(assignee.get()));
        } else {
            return ResponseEntity.ok(tasksService.getAllTasks());
        }

    }

    @GetMapping("/api/tasks/{taskId}/comments")
    @ResponseBody
    public ResponseEntity<List<CommentDTO>> getAllComments(@PathVariable(value = "taskId") Long taskId) {
        return ResponseEntity.ok(tasksService.getCommentsByTaskId(taskId));
    }

    @PostMapping("/api/tasks")
    @ResponseBody
    public ResponseEntity<CreatedTaskDTO> createTask(@Valid @RequestBody CreateTaskRequest createTaskRequest) {
        return ResponseEntity.ok(tasksService.createTask(createTaskRequest));
    }

    @PutMapping("/api/tasks/{taskId}/assign")
    @ResponseBody
    public ResponseEntity<CreatedTaskDTO> assignTask(@PathVariable("taskId") Long taskId,
                                              @Valid @RequestBody AssigneeDTO assigneeDTO) {
        return ResponseEntity.ok(tasksService.updateAssignee(taskId, assigneeDTO.getAssignee()));
    }

    @PutMapping("/api/tasks/{taskId}/status")
    @ResponseBody
    public ResponseEntity<CreatedTaskDTO> assignTask(@PathVariable("taskId") Long taskId,
                                              @Valid @RequestBody StatusDTO statusDTO) {
        return ResponseEntity.ok(tasksService.updateStatus(taskId, statusDTO.getStatus()));
    }

    @PostMapping("/api/tasks/{taskId}/comments")
    @ResponseBody
    public ResponseEntity<TaskDTO> commentTask(@PathVariable("taskId") Long taskId,
                                               @Valid @RequestBody NewCommentDTO newCommentDTO) {
        tasksService.commentTask(taskId, newCommentDTO.getText());
        return ResponseEntity.ok().build();
    }
}
