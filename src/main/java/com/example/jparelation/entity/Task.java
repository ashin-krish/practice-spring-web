package com.example.jparelation.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Task
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    String title;
    String description;

    enum STATUS{
             PENDING,
            APPROVED,
            REJECTED,
            COMPLETED
}


LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;




}
