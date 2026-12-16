package com.saksak.portfolio.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "socialLinks")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter

public class SocialLink {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long socialId;
    private String socialName;
    private String url;
    // for telegram username
    private String displayText;

}
