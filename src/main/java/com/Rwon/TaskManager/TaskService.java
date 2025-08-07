package com.Rwon.TaskManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TaskService {

    private static final Logger log = LogManager.getLogger(TaskService.class);
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public Task getTaskById(UUID uuid){
        return taskRepository.findById(uuid).orElseThrow(IllegalArgumentException::new);
    }

    public void addTask(Task task) {
            taskRepository.save(task);
    }

    public void deleteTaskById(UUID uuid){
        taskRepository.deleteById(uuid);
    }

    public Boolean taskAlreadyExists(Task task){
        List<Task> list = getAllTasks();
        return list.contains(task);

    }
}
