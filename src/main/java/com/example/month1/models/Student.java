package com.example.month1.models;

//@Component
public class Student {
    private Long id;
    private String name;
    private String email;
    private float gpa;

    public Student(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.gpa = 0;
    }

    void test() {
        System.out.println("Student");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public float getGpa() {
        return gpa;
    }

    public void setGpa(float gpa) {
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}
