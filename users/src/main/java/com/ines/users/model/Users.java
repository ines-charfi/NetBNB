package com.ines.user.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users") // "user" est souvent un mot réservé en SQL
@Data @NoArgsConstructor @AllArgsConstructor
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    @Column(unique = true)
    private String email;

    private String password;
    private String role; // "USER" ou "OWNER"
}