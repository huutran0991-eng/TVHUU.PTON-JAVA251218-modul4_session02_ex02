package com.re.session02_ex02.controller;

import com.re.session02_ex02.model.entity.Employee;
import com.re.session02_ex02.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Chú thích @RestController tiếp nhận các Yêu cầu HTTP và trả về dữ liệu dạng JSON
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    // Tiêm @Autowired EmployeeService vào Controller
    @Autowired
    private EmployeeService employeeService;

    /**
     * Endpoint lấy tất cả nhân viên: GET http://localhost:8080/employees
     */
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
}
