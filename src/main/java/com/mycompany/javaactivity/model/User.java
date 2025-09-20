/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.model;

/**
 *
 * @author Ian Humprey Coronado
 */
public class User {
    String username;
    char[] password;
    String role;
    
    public User(String username, char[] password, String role) {
    this.username = username;
    this.password = password;
    this.role = role;
    }
    
    public String getUsername() {
        return username;
    }
    public char[] getPassword() {
        return password;
    }
    public String getRole() {
        return role;
    }
}
