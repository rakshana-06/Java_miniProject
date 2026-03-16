package com.employee.login.controller;

import com.employee.login.model.Employee;
import com.employee.login.model.User;
import com.employee.login.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/employees")
public class EmployeeController {
	@Autowired
	private EmployeeService employeeService;
// List all employees
    @GetMapping
    public String viewEmployeeList(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }

        List<Employee> employeeList = employeeService.getAllEmployees();
        model.addAttribute("employees", employeeList);
        model.addAttribute("role", user.getRole());
        model.addAttribute("username", user.getUsername());
        return "employee-list";
    }
// Show add employee form (admin only)
    @GetMapping("/add")
    public String showAddForm(Model model, HttpSession session) {
 User user = (User) session.getAttribute("loggedInUser");
if (user == null || !"admin".equalsIgnoreCase(user.getRole())) {
return "redirect:/employees";
}
model.addAttribute("employee", new Employee());
        return "employee-form";
    }
// Handle add/update form submit (admin only)
    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee, HttpSession session) {
    	User user = (User) session.getAttribute("loggedInUser");
    	if (user == null || !"admin".equalsIgnoreCase(user.getRole())) {
            return "redirect:/employees";
        }
    	employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    // Show update form (admin only)
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"admin".equalsIgnoreCase(user.getRole())) {
            return "redirect:/employees";
        }

        Employee employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        return "employee-form";
    }

    // Delete employee (admin only)
    @GetMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable("id") Long id, HttpSession session) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null || !"admin".equalsIgnoreCase(user.getRole())) {
            return "redirect:/employees";
        }

        employeeService.deleteEmployeeById(id);
        return "redirect:/employees";
    }
}


