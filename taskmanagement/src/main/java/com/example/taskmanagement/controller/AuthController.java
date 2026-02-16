package com.example.taskmanagement.controller;

import com.example.taskmanagement.dto.UserDto;
import com.example.taskmanagement.entity.User;
import com.example.taskmanagement.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final UserService userService;
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("user", new UserDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute UserDto userDto, Model model) {
        if (userService.findByUsername(userDto.getUsername()).isPresent()) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }
        User u = new User(userDto.getUsername(), userDto.getPassword(), userDto.getEmail());
        
        userService.register(u); // saving the user to the database
        model.addAttribute("message", "Registration successful");
        return "register_success";     
    }

    @GetMapping("/login")
    public String showLogin(Model model) {
        model.addAttribute("user", new UserDto());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute UserDto userDto, HttpSession session, Model model) {
        var opt = userService.findByUsername(userDto.getUsername());
        if (opt.isPresent() && opt.get().getPassword().equals(userDto.getPassword())) {
            session.setAttribute("loggedUserId", opt.get().getId());
            session.setAttribute("loggedUsername", opt.get().getUsername());
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}

