package com.lovable.clone.com.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "users")
public class User {

    @Id @GeneratedValue(strategy = GenerationType.SEQUENCE)
    Long id;

    @Column(unique = true)
    String email;

    String passwordHash;
    String name;
    String avatarUrl;

    Instant createdAt;
    Instant updatedAt;
    Instant deletedAt; // use for soft delete
}
