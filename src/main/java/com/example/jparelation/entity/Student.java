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
}
