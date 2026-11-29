package com.eventmanagement.eventmanagmentsystem.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100) private String name;
    @Column(nullable = false, unique = true, length = 150) private String email;
    @JsonIgnore @Column(nullable = false, length = 100) private String password;
    @Column(nullable = false, length = 20) private String role = "USER";

    public User() {}
    public User(String name, String email, String password, String role) { this.name=name; this.email=email; this.password=password; this.role=role; }
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String v){this.name=v;}
    public String getEmail(){return email;} public void setEmail(String v){this.email=v;}
    public String getPassword(){return password;} public void setPassword(String v){this.password=v;}
    public String getRole(){return role;} public void setRole(String v){this.role=v;}
}
