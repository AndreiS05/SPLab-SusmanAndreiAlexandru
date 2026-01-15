package com.exemplu.task_manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class WebController {

    @Autowired
    private TaskRepository repository;

    private final List<String> daysOfWeek = Arrays.asList(
        "Luni", "Marti", "Miercuri", "Joi", "Vineri", "Sambata", "Duminica"
    );

    @GetMapping("/")
    public String showTaskList(Model model) {
        model.addAttribute("tasks", repository.findAll());
        model.addAttribute("days", daysOfWeek);
        return "index";
    }

    @PostMapping("/add")
    public String addTask(String description, String day) {
        if (description != null && !description.isEmpty()) {
            repository.save(new Task(description, false, day));
        }
        return "redirect:/";
    }


    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/toggle/{id}")
    public String toggleTask(@PathVariable Long id) {
        Task task = repository.findById(id).orElse(null);
        if (task != null) {
            task.setCompleted(!task.isCompleted()); 
            repository.save(task);
        }
        return "redirect:/";
    }
}
