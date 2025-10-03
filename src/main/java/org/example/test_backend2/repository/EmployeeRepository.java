package org.example.test_backend2.repository;


import org.example.test_backend2.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByDepartmentId(Long departmentId);
    List<Employee> findAllByOrderByAgeAsc();

    List<Employee> findByDepartmentIdOrderByAgeAsc(Long deptId);
}

