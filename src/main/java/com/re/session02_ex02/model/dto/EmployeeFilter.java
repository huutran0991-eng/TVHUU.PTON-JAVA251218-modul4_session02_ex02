package com.re.session02_ex02.model.dto;


/**
 * Class DTO dùng để gom nhóm các tham số lọc tìm kiếm nhân viên nâng cao.
 */
public class EmployeeFilter {

    private String name;
    private String department;

    // Constructor rỗng (Bắt buộc để Spring binding dữ liệu từ URL)
    public EmployeeFilter() {
    }

    public EmployeeFilter(String name, String department) {
        this.name = name;
        this.department = department;
    }

    // Getters và Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}