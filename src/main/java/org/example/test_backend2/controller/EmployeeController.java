package org.example.test_backend2.controller;

import org.example.test_backend2.model.Employee;
import org.example.test_backend2.repository.DepartmentRepository;
import org.example.test_backend2.service.EmployeeService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final DepartmentRepository departmentRepository;

    public EmployeeController(EmployeeService employeeService, DepartmentRepository departmentRepository) {
        this.employeeService = employeeService;
        this.departmentRepository = departmentRepository;
    }

    @GetMapping
    public String listEmployees(@RequestParam(value = "departmentId", required = false) Long departmentId,
                                @RequestParam(value = "sort", required = false) String sort,
                                Model model) {
        List<Employee> employees;

        if (departmentId != null) {
            employees = "age".equals(sort)
                    ? employeeService.getEmployeesByDepartmentSortedByAge(departmentId)
                    : employeeService.getEmployeesByDepartment(departmentId);
        } else {
            employees = "age".equals(sort)
                    ? employeeService.getAllEmployeesSortedByAge()
                    : employeeService.getAllEmployees();
        }

        model.addAttribute("employees", employees);
        model.addAttribute("departments", departmentRepository.findAll());
        model.addAttribute("selectedDept", departmentId);
        model.addAttribute("sort", sort);

        return "employee-list";
    }


    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentRepository.findAll());
        return "employee-form";
    }

    @PostMapping("/save")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    @GetMapping("edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Employee employee = employeeService.getEmployeeById(id).orElseThrow(() -> new IllegalArgumentException("Invalid employee Id:" + id));
        model.addAttribute("employee", employee);
        model.addAttribute("departments", departmentRepository.findAll());
        return "employee-form";
    }

    @GetMapping("delete/{id}")
    public String deleteEmployee(@PathVariable("id") Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }
}
