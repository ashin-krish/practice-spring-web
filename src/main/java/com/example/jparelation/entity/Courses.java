package com.example.jparelation.entity;


import jakarta.persistence.*;

import java.util.List;

@Entity
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    String courseName;
    String duration;

    @ManyToMany(mappedBy = "courses",cascade = CascadeType.ALL)
    private List<Student> students;




}
