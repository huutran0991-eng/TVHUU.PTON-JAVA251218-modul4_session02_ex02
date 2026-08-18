package com.re.session02_ex02.repository;

import com.re.session02_ex02.model.entity.Employee;
import org.springframework.stereotype.Repository;
import com.re.session02_ex02.model.dto.EmployeeFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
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
    //Tìm nhân viên theo ID

    public Optional<Employee> findById(Long id) {
        return employeeList.stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst();
    }

    /**
     * Tìm kiếm nhân viên theo tên (Không phân biệt hoa thường)
     */
    public List<Employee> findByName(String name) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employeeList) {
            if (name != null && emp.getFullName().toLowerCase().contains(name.toLowerCase())) {
                result.add(emp);
            }
        }
        return result;
    }

    /**
     * Lọc nhân viên nâng cao kết hợp cả tên và phòng ban
     */
    public List<Employee> filterEmployees(EmployeeFilter filter) {
        List<Employee> result = new ArrayList<>();
        for (Employee emp : employeeList) {
            boolean matchName = (filter.getName() == null || filter.getName().trim().isEmpty())
                    || emp.getFullName().toLowerCase().contains(filter.getName().toLowerCase());

            boolean matchDept = (filter.getDepartment() == null || filter.getDepartment().trim().isEmpty())
                    || emp.getDepartment().equalsIgnoreCase(filter.getDepartment());

            if (matchName && matchDept) {
                result.add(emp);
            }
        }
        return result;
    }
    /**
     * Hàm lưu nhân viên (Dùng chung cho cả thêm mới)
     */
    public void save(Employee employee) {
        employeeList.add(employee);
    }

    /**
     * Hàm xóa nhân viên theo ID
     */
    public void deleteById(Long id) {
        // removeIf sẽ xóa phần tử nếu điều kiện trả về true
        employeeList.removeIf(emp -> emp.getId().equals(id));
    }
}