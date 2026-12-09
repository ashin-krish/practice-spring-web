package com.example.jparelation.entity;


import jakarta.persistence.*;

import java.util.List;

@Entity
public class Student {
    @Id
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    String name;
    String email;

    @ManyToMany()
    @JoinTable(name = "Stud_course",
    joinColumns = @JoinColumn(name = "std_id"),
    inverseJoinColumns = @JoinColumn(name = "course_id"))
    private List<Courses> coursesList;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Courses> getCoursesList() {
        return coursesList;
    }

    public void setCoursesList(boolean coursesList) {
        this.coursesList = coursesList;
    }
}
