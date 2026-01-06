package com.example.sms.model;

public class Student {
    private Long studentId;
    private String name;
    private String gender;
    private String email;
    private String phone;

    public Student() {}

    public Student(Long studentId, String name, String gender, String email, String phone) {
        this.studentId = studentId;
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.phone = phone;
    }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
