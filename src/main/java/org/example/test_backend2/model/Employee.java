package org.example.test_backend2.model;


import jakarta.persistence.*;

@Entity
@Table(name ="employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeCode;   // Mã nhân viên
    private String name;           // Tên nhân viên
    private int age;               // Tuổi nhân viên
    private int salary;         // Lương nhân viên

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    public Employee(int age, Department department, String employeeCode, Long id, String name, int salary) {
        this.age = age;
        this.department = department;
        this.employeeCode = employeeCode;
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public Employee() {

    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
}
