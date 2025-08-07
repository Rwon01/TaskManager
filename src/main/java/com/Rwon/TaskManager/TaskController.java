package com.Rwon.TaskManager;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("api/v1/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    @GetMapping()
    public ResponseEntity<List<Task>> getAllTasks(){
        List<Task> allTasks = taskService.getAllTasks();
        return ResponseEntity.ok(allTasks);
    }

    @GetMapping("{uuid}")
    public ResponseEntity<Task> getTaskById(@PathVariable UUID uuid){
        Task task = taskService.getTaskById(uuid);
        if (task == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(task);
    }

    @PostMapping()
    public ResponseEntity<Void> addTask(@RequestBody Task task){
        if (taskService.taskAlreadyExists(task)){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        taskService.addTask(task);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }

    @DeleteMapping
    public ResponseEntity<Void> removeTask(@PathVariable UUID uuid){
        taskService.deleteTaskById(uuid);
        return new ResponseEntity<>(HttpStatus.ACCEPTED);
    }


}
