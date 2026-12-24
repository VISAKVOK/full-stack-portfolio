package com.saksak.portfolio.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "form-request")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Form {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    private String name;
    private String emailAddress;
    private String subject;
    private String message;

}
