package org.data2.taskmanager1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TaskController {

    private TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String index(Model model){
        model.addAttribute("tasks", taskService.findAll());
        return "index";
    }

    @PostMapping("/tasks")
    public String addTask(@RequestParam String description){
        taskService.addTask(description);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/toggle")
    public String toggleTask(@PathVariable int id){
        taskService.toggleTask(id);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable int id){
        taskService.deleteTask(id);
        return "redirect:/";
    }

}
