package org.example.test_backend2.service;

import org.example.test_backend2.model.Employee;
import org.example.test_backend2.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public List<Employee> getEmployeesByDepartment(Long departmentId) {
        return employeeRepository.findByDepartmentId(departmentId);
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
    public List<Employee> getAllEmployeesSortedByAge() {
        return employeeRepository.findAllByOrderByAgeAsc();
    }



    public List<Employee> getEmployeesByDepartmentSortedByAge(Long deptId) {
        return employeeRepository.findByDepartmentIdOrderByAgeAsc(deptId);
    }
}
