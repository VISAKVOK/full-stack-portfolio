package com.saksak.portfolio.entity;

import com.saksak.portfolio.enums.SkillCategory;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "skills")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class Skill {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long skillId;
    private String name;
    private String icon;

}
