package com.example.sms.model;

public class Faculty {
    private Long facultyId;
    private String facultyName;
    private String deanName;

    public Faculty() {}

    public Faculty(Long facultyId, String facultyName, String deanName) {
        this.facultyId = facultyId;
        this.facultyName = facultyName;
        this.deanName = deanName;
    }

    public Long getFacultyId() { return facultyId; }
    public void setFacultyId(Long facultyId) { this.facultyId = facultyId; }

    public String getFacultyName() { return facultyName; }
    public void setFacultyName(String facultyName) { this.facultyName = facultyName; }

    public String getDeanName() { return deanName; }
    public void setDeanName(String deanName) { this.deanName = deanName; }
}
