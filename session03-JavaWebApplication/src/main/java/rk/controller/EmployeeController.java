package rk.controller;

import rk.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employees")
    public String listEmployees(Model model) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Nguyen Van A", "Đào tạo", 1200.0),
                new Employee(2, "Tran Thi B", "Đào tạo", 1500.0),
                new Employee(3, "Le Van C", "Đào tạo", 1000.0)
        );
        model.addAttribute("employees", employees);
        return "employeeList";
    }
}
