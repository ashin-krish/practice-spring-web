package com.example.jparelation.entity;


import jakarta.persistence.*;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    String userName;
    String password;
    String role;



    @OneToMany
    private List<Task> taskList;
}
