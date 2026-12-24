package com.saksak.portfolio.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "education")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Education {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    private String schoolName;
    private String major;
    private String yearStudy;
    @Column(length = 1000)
    private String description;

}
