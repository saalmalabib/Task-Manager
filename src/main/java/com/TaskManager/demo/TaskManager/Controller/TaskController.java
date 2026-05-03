package com.TaskManager.demo.TaskManager.Controller;

import com.TaskManager.demo.TaskManager.Entity.Task;
import com.TaskManager.demo.TaskManager.Service.TaskService;
import com.TaskManager.demo.TaskManager.TaskRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.TaskManager.demo.TaskManager.TaskRequest;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping
    public List<Task> getTasks() { return service.getAllTasks();}

    @GetMapping("/{id}")
    public Task getTask(@PathVariable Long id) {return service.getTaskById(id);}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Task createTask(@Valid @RequestBody TaskRequest request) {return service.create(request);}

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequest request)
    {return service.update(id, request);}

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id) { service.delete(id);}
}
