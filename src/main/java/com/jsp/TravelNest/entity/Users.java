package com.jsp.TravelNest.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

@Entity
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long userid;
    private String name;
    @Email
    @Column(unique = true)
    private String email;
    private String password;
    private Role role;

}
