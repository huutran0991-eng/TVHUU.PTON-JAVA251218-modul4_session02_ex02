package com.re.session02_ex02.repository;

import com.re.session02_ex02.model.entity.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

/**
 * Chú thích @Repository báo cho Spring Boot biết đây là tầng truy xuất dữ liệu
 */
@Repository
public class EmployeeRepository {

    // Danh sách List giả lập bộ nhớ lưu trữ
    private final List<Employee> employeeList = new ArrayList<>();

    // Khởi tạo sẵn một số dữ liệu nhân viên mẫu
    public EmployeeRepository() {
        employeeList.add(new Employee(1L, "Nguyễn Văn A", "anguyen@gmail.com", "Phòng CNTT"));
        employeeList.add(new Employee(2L, "Trần Thị B", "btran@gmail.com", "Phòng Nhân sự"));
    }

    /**
     * Hàm lấy toàn bộ danh sách nhân viên từ List
     */
    public List<Employee> findAll() {
        return employeeList;
    }
}