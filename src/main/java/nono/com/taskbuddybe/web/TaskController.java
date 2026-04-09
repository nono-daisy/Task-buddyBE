package nono.com.taskbuddybe.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nono.com.taskbuddybe.domain.Task;
import nono.com.taskbuddybe.dto.TaskCreateRequest;
import nono.com.taskbuddybe.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createNewTask(@Valid @RequestBody TaskCreateRequest request) {
        Task task = taskService.createNewTask(request.toDocument());
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }

    @GetMapping()
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.findAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getSingleTask(@PathVariable String id) {
        Optional<Task> taskOp = taskService.findOneTaskById(id);
        return taskOp.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

}
