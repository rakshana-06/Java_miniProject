package com.employee.login.controller;
//Importing the classes required
import com.employee.login.model.User;
import com.employee.login.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
@Controller
public class PasswordController {
	@Autowired//to manage user operations
	private UserService userService;
	@Autowired
	    private BCryptPasswordEncoder passwordEncoder;
//To display change password form
	    @GetMapping("/change-password")
	    public String showChangePasswordPage(HttpSession session, Model model) {
	        User user = (User) session.getAttribute("loggedInUser");
	        if (user == null) {
	            return "redirect:/login";
	        }
	        return "change-password";
	    }
//Handling form submissions to change passwords
	    @PostMapping("/change-password")
	    public String changePassword(@RequestParam String oldPassword,
	                                 @RequestParam String newPassword,
	                                 @RequestParam String confirmPassword,
	                                 HttpSession session,
	                                 Model model) {
	        User user = (User) session.getAttribute("loggedInUser");
//redirect to login page if expired
	        if (user == null) {
	            return "redirect:/login";
	        }

	        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
	            model.addAttribute("error", "Old password is incorrect.");
	            return "change-password";
	        }

	        if (!newPassword.equals(confirmPassword)) {
	            model.addAttribute("error", "New passwords do not match.");
	            return "change-password";
	        }
//Update password
	        user.setPassword(passwordEncoder.encode(newPassword));
	        userService.saveUser(user);

	        model.addAttribute("message", "Password changed successfully.");
	        session.invalidate(); // Logout
	        // Redirect to login page 
	        return "redirect:/login?passwordChanged=true";

	    }
	}

