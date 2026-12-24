package com.saksak.portfolio.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "feature-project")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Project {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    private String imageURL;
    private String typesOfProject;
    private String projectName;
    private String description;
    private List<String> teachStack;
    private String githubURL;
    private String liveDemo;

}
