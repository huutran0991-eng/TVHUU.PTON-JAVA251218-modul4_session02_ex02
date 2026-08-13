package com.re.session02_ex02.controller;

import com.re.session02_ex02.model.dto.EmployeeFilter;
import com.re.session02_ex02.model.entity.Employee;
import com.re.session02_ex02.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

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
    /**
     * API 1: Lấy chi tiết nhân viên theo ID
     * URL: GET http://localhost:8080/api/employees/1
     * Chú thích @PathVariable giúp lấy giá trị {id} trên đường dẫn
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);
        if (employee != null) {
            return ResponseEntity.ok(employee);
        }
        return ResponseEntity.notFound().build(); // Trả về HTTP Status 404 nếu không thấy
    }

    /**
     * API 2: Tìm kiếm nhân viên theo tên (Cách 1)
     * URL: GET http://localhost:8080/api/employees/search?name=Tuan
     * Chú thích @RequestParam giúp hứng tham số ?name=... từ URL
     */
    @GetMapping("/search")
    public List<Employee> searchEmployeesByName(@RequestParam(name = "name", required = false) String name) {
        return employeeService.searchEmployeesByName(name);
    }

    /**
     * API 3: Tìm kiếm nhân viên nâng cao (Cách 2)
     * URL: GET http://localhost:8080/api/employees/filter?name=Tuan&department=IT
     * Chú thích @ModelAttribute giúp tự động gom các tham số ?name=...&department=... vào đối tượng EmployeeFilter
     */
    @GetMapping("/filter")
    public List<Employee> filterEmployees(@ModelAttribute EmployeeFilter filter) {
        return employeeService.filterEmployees(filter);
    }
}
