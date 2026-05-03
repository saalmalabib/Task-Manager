package com.TaskManager.demo.TaskManager.Service;

import com.TaskManager.demo.TaskManager.Entity.Task;
import com.TaskManager.demo.TaskManager.TaskNotFoundException;
import com.TaskManager.demo.TaskManager.Repository.*;
import com.TaskManager.demo.TaskManager.TaskRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepo repo;

    public TaskService(TaskRepo repo) {
        this.repo = repo;
    }

    public List<Task> getAllTasks(){
        return repo.findAll();
    }

    public Task getTaskById(Long id){
        return repo.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    public Task create(TaskRequest request){
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        return repo.save(task);
    }

    public Task update(Long id, TaskRequest request){
        Task task = getTaskById(id);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setCompleted(request.isCompleted());
        return repo.save(task);
    }

    public void delete(Long id){repo.deleteById(id);}
}
