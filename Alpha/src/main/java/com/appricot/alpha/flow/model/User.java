package com.appricot.alpha.flow.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column
    private int age;

    @Column
    private String hashPassword;

    @Column
    private String username;

    public User (){}

    public User(String name, int age, String hashPassword, String username) {
        this.name = name;
        this.age = age;
        this.hashPassword = hashPassword;
        this.username = username;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setHashPassword(String hashPassword) {
        this.hashPassword = hashPassword;
    }

    public Long getId() {
        return id;
    }

    public String getHashPassword() {
        return hashPassword;
    }

    public String getUsername() {
        return username;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
