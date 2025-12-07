package com.ToDoList.Activity.Controller;

import com.ToDoList.Activity.Entity.Task;
import com.ToDoList.Activity.Service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Controller
//@ResponseBody
//@RestController
public class TaskController {
    private TaskService taskService;
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/")
    public  String  getAllTask(Model model){
        List<Task> tasks=taskService.getAllTasks();
        model.addAttribute("tasks",tasks);
        return "tasks";
    }
    @PostMapping("/")
    public String createTask(@RequestParam String title){
        taskService.createTask(title);
        return "redirect:/";

    }
    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        taskService.delete(id);
        return "redirect:/";
     }
    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id){
        taskService.toggle(id);
        return "redirect:/";
    }

}
