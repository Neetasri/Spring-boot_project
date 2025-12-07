package com.ToDoList.Activity.Service;

import com.ToDoList.Activity.Entity.Task;
import com.ToDoList.Activity.Repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
     private TaskRepository taskRepository;

      public TaskService(TaskRepository taskRepository) {
          this.taskRepository = taskRepository;
      }
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void createTask(String title) {
          Task task = new Task();
          task.setTitle(title);
          task.setCompleted(false);
          taskRepository.save(task);

    }

    public void delete(Long id) {
          taskRepository.deleteById(id);
    }

    public void toggle(Long id) {
         Task task= taskRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid id"));
         task.setCompleted(!task.isCompleted());
         taskRepository.save(task);

    }
}
