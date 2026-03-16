package com.employee.login.controller;

import com.employee.login.model.User;
import com.employee.login.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {
	@Autowired
    private UserService userService;

    // Show login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    // Handle login POST
    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password,
                        HttpSession session,
                        Model model) {
    	User user = userService.authenticate(username, password);
        System.out.println("User Authenticated: " + user);
        if (user != null) {
            session.setAttribute("loggedInUser", user);
            return "redirect:/employees";
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }
    }

    // Logout handler
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login?logout";
    }
}
