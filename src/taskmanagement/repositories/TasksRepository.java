package taskmanagement.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import taskmanagement.management.Task;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TasksRepository extends JpaRepository<Task,Long> {
    Optional<Task> findById(Long taskId);
    List<Task> findAllByOrderByIdDesc();
    List<Task> findAllByAuthorIgnoreCaseOrderByIdDesc(String author);
    List<Task> findAllByAssigneeIgnoreCaseOrderByIdDesc(String assignee);
    List<Task> findAllByAuthorAndAssigneeIgnoreCaseOrderByIdDesc(String author, String assignee);
}
