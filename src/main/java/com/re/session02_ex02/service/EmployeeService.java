package com.re.session02_ex02.service;


import com.re.session02_ex02.model.entity.Employee;
import com.re.session02_ex02.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.re.session02_ex02.model.dto.EmployeeFilter;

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
    // 1. Lấy chi tiết nhân viên theo ID
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    // 2. Tìm kiếm nhân viên theo tên
    public List<Employee> searchEmployeesByName(String name) {
        return employeeRepository.findByName(name);
    }

    // 3. Lọc nhân viên bằng EmployeeFilter
    public List<Employee> filterEmployees(EmployeeFilter filter) {
        return employeeRepository.filterEmployees(filter);
    }
    // 4. Thêm mới nhân viên
    public Employee createEmployee(Employee employee) {
        // Giả lập cơ chế Auto-increment ID của Database
        Long newId = employeeRepository.findAll().stream()
                .mapToLong(Employee::getId)
                .max().orElse(0L) + 1;

        employee.setId(newId);
        employeeRepository.save(employee);
        return employee;
    }

    // 5. Cập nhật nhân viên
    public Employee updateEmployee(Long id, Employee updatedInfo) {
        // Tận dụng lại hàm getEmployeeById đã có
        Employee existingEmployee = getEmployeeById(id);

        if (existingEmployee != null) {
            // Cập nhật các trường thông tin mới
            existingEmployee.setFullName(updatedInfo.getFullName());
            existingEmployee.setEmail(updatedInfo.getEmail());
            existingEmployee.setDepartment(updatedInfo.getDepartment());
            // Vì dùng In-memory (List chứa các tham chiếu bộ nhớ), khi dùng Setter là data tự động cập nhật
            return existingEmployee;
        }
        return null; // Không tìm thấy
    }

    // 6. Xóa nhân viên
    public boolean deleteEmployee(Long id) {
        if (getEmployeeById(id) != null) {
            employeeRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
