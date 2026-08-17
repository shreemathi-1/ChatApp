package com.ChatApp.Dev.features.authentication.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "users")
public class AuthenticationUser {
    @Id
    private long id;
    private String email;
    private String password;

    public AuthenticationUser(long id, String email, String password) {
        this.id = id;
        this.email = email;
        this.password = password;
    }

    public AuthenticationUser()
    {
    }

    public long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
