package taskmanagement.management;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import taskmanagement.auth.AccountService;
import taskmanagement.repositories.CommentRepository;
import taskmanagement.repositories.TasksRepository;

import java.util.List;
import java.util.Optional;

import static taskmanagement.management.Task.Status.CREATED;

@Service
public class TasksService {
    private final TasksRepository tasksRepository;
    private final CommentRepository commentRepository;
    private final DtoMapper dtoMapper;
    private final AccountService accountService;

    public TasksService(TasksRepository tasksRepository, CommentRepository commentRepository, DtoMapper dtoMapper, AccountService accountService) {
        this.tasksRepository = tasksRepository;
        this.commentRepository = commentRepository;
        this.dtoMapper = dtoMapper;
        this.accountService = accountService;
    }

    public CreatedTaskDTO createTask(CreateTaskRequest createTaskRequest) {
        Task task = new Task();
        task.setTitle(createTaskRequest.getTitle());
        task.setDescription(createTaskRequest.getDescription());
        task.setStatus(CREATED);
        task.setAuthor(SecurityContextHolder.getContext().getAuthentication().getName().toLowerCase());
        Task createdTask = tasksRepository.saveAndFlush(task);
        return dtoMapper.mapCreatedTaskToDto(createdTask);
    }

    public CreatedTaskDTO updateAssignee(Long id, String assignee) {
        Task task = tasksRepository.getOne(id);
        String authUserEmail = SecurityContextHolder.getContext().getAuthentication().getName().toLowerCase();
        if (task != null && (accountService.checkEmail(assignee) || assignee.equals("none"))) {
            if (authUserEmail.equals(task.getAuthor()) || authUserEmail.equals(task.getAssignee())) {
                task.setAssignee(assignee);
                return dtoMapper.mapCreatedTaskToDto(tasksRepository.save(task));
            } else {
                throw new AccountNotAuthorOrAssigneeException();
            }
        } else {
            throw new TaskDoesNotExistException();
        }
    }

    public CreatedTaskDTO updateStatus(Long id, String status) {
        Task task = tasksRepository.getOne(id);
        // TODO-01 ohne lowercase?
        String authUserEmail = SecurityContextHolder.getContext().getAuthentication().getName().toLowerCase();
        if (task != null) {
            if (authUserEmail.equals(task.getAuthor()) || authUserEmail.equals(task.getAssignee())) {
                task.setStatus(Task.Status.valueOf(status));
                return dtoMapper.mapCreatedTaskToDto(tasksRepository.save(task));
            } else {
                throw new AccountNotAuthorOrAssigneeException();
            }
        } else {
            throw new TaskDoesNotExistException();
        }
    }

    public TaskDTO commentTask(Long id, String text) {
        Task task = tasksRepository.getOne(id);
        String author = SecurityContextHolder.getContext().getAuthentication().getName();
        if (task != null) {
            Comment comment = new Comment(id, text, author);
            commentRepository.save(comment);
            task.getComments().add(comment);
            return dtoMapper.mapTaskToDto(tasksRepository.save(task));
        } else {
            throw new TaskDoesNotExistException();
        }
    }

    public List<TaskDTO> getAllTasks() {
        List<Task> tasks = tasksRepository.findAllByOrderByIdDesc();
        return tasks.stream().map(task -> dtoMapper.mapTaskToDto(task)).toList();
    }

    public List<TaskDTO> getTasksByAuthor(String author) {
        List<Task> tasks = tasksRepository.findAllByAuthorIgnoreCaseOrderByIdDesc(author);
        return tasks.stream().map(task -> dtoMapper.mapTaskToDto(task)).toList();
    }

    public List<TaskDTO> getTasksByAssignee(String assignee) {
        List<Task> tasks = tasksRepository.findAllByAssigneeIgnoreCaseOrderByIdDesc(assignee);
        return tasks.stream().map(task -> dtoMapper.mapTaskToDto(task)).toList();
    }

    public List<TaskDTO> getTasksByAuthorAndAssignee(String author, String assignee) {
        List<Task> tasks = tasksRepository.findAllByAuthorAndAssigneeIgnoreCaseOrderByIdDesc(author, assignee);
        return tasks.stream().map(task -> dtoMapper.mapTaskToDto(task)).toList();
    }

    public List<CommentDTO> getCommentsByTaskId(Long taskId) {
        Optional<Task> task = tasksRepository.findById(taskId);
        if (task.isPresent()) {
            List<Comment> comments = commentRepository.findAllByTaskIdOrderByIdDesc(taskId);
            List<CommentDTO> commentDTOS = comments.stream()
                    .map(comment -> dtoMapper.mapCommentToDto(comment))
                    .toList();
            return commentDTOS;
        } else {
            throw new TaskDoesNotExistException();
        }
    }
}
