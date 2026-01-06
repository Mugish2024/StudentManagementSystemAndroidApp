package com.example.sms.model;

public class Course {
    private Long courseId;
    private String title;
    private String code;
    private Integer credits;

    public Course() {}

    public Course(Long courseId, String title, String code, Integer credits) {
        this.courseId = courseId;
        this.title = title;
        this.code = code;
        this.credits = credits;
    }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
}
