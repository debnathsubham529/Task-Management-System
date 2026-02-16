package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.TaskDto;
import com.example.taskmanagement.entity.Task;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.service.TaskService;
import com.example.taskmanagement.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;

    public TaskController(TaskService taskService, UserService userService) {
        this.taskService = taskService;
        this.userService = userService;
    }

    @GetMapping({"/", "/home"})
    public String home(HttpSession session, Model model) {
        Object uid = session.getAttribute("loggedUserId");
        if (uid == null) return "redirect:/login";
        Long userId = (Long) uid;
        User user = userService.findById(userId).orElse(null);
        if (user == null) return "redirect:/login";
        List<Task> tasks = taskService.getByUser(user);
        model.addAttribute("user", user);
        model.addAttribute("tasks", tasks);
        return "home";
    }

    @GetMapping("/tasks")
    public String viewTasks(HttpSession session, Model model) {
        Object uid = session.getAttribute("loggedUserId");
        if (uid == null) return "redirect:/login";
        Long userId = (Long) uid;
        User user = userService.findById(userId).orElse(null);
        if (user == null) return "redirect:/login";
        model.addAttribute("tasks", taskService.getByUser(user));
        return "viewtask";
    }

    @GetMapping("/tasks/add")
    public String showAddTask(Model model) {
        model.addAttribute("task", new TaskDto());
        return "addtask";
    }

    @PostMapping("/tasks/add")
    public String addTask(@ModelAttribute TaskDto taskDto, HttpSession session, Model model) {
        Object uid = session.getAttribute("loggedUserId");
        if (uid == null) return "redirect:/login";
        Long userId = (Long) uid;
        User user = userService.findById(userId).orElse(null);
        if (user == null) return "redirect:/login";

        Task task = new Task();
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        if (taskDto.getDueDate() != null && !taskDto.getDueDate().isBlank()) {
            task.setDueDate(LocalDate.parse(taskDto.getDueDate()));
        }
        task.setStatus(taskDto.getStatus() == null ? "PENDING" : taskDto.getStatus());
        task.setUser(user);
        taskService.create(task);

        return "redirect:/tasks";
    }

    @GetMapping("/tasks/delete/{id}")
    public String deleteTask(@PathVariable Long id, HttpSession session) {
        Object uid = session.getAttribute("loggedUserId");
        if (uid == null) return "redirect:/login";

        Long userId = (Long) uid;
        Task task = taskService.getById(id).orElse(null);
        if (task != null && task.getUser().getId().equals(userId)) {
            taskService.delete(id);
        }
        return "redirect:/tasks";
    }

    // --- New method for changing task status ---
    @GetMapping("/tasks/status/{id}")
    public String changeStatus(@PathVariable Long id, @RequestParam String status, HttpSession session) {
        Object uid = session.getAttribute("loggedUserId");
        if (uid == null) return "redirect:/login";

        Task task = taskService.getById(id).orElse(null);
        if (task == null) return "redirect:/tasks";

        Long userId = (Long) uid;
        if (!task.getUser().getId().equals(userId)) return "redirect:/tasks";

        task.setStatus(status);
        taskService.update(task);
        return "redirect:/tasks";
    }
}
