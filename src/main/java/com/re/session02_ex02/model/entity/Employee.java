package com.re.session02_ex02.model.entity;

/**
 * Class Employee đóng vai trò là Entity (Thực thể đại diện cho dữ liệu Nhân viên)
 */
public class Employee {

    private Long id;
    private String fullName;
    private String email;
    private String department;

    // Constructor rỗng (Khuyên dùng trong Java/Spring)
    public Employee() {
    }

    // Constructor khởi tạo đầy đủ thuộc tính
    public Employee(Long id, String fullName, String email, String department) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.department = department;
    }

    // Các hàm Getter và Setter để truy xuất dữ liệu
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
