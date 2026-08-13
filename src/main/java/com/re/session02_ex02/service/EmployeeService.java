package com.re.session02_ex02.service;


import com.re.session02_ex02.model.entity.Employee;
import com.re.session02_ex02.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Chú thích @Service báo cho Spring Boot biết đây là tầng xử lý logic nghiệp vụ
 */
@Service
public class EmployeeService {

    // Khai báo phụ thuộc
    @Autowired
    private EmployeeRepository employeeRepository;

    /**
     * Gọi hàm từ Repository để lấy danh sách nhân viên
     */
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}
