/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.service.Impl;
import com.mycompany.javaactivity.model.LoginModel;
import com.mycompany.javaactivity.service.LoginManager;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ian Humprey Coronado
 */
public class LoginImpl implements LoginManager {
    private final List<LoginModel> loginCredentials = new ArrayList<>();

    public LoginImpl() {
        // Default accounts
        loginCredentials.add(new LoginModel("admin", "1234", "admin"));
        loginCredentials.add(new LoginModel("user", "1234", "customer"));
    }

    @Override
    public LoginModel authenticate(String username, String password) {
        for (LoginModel user : loginCredentials) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null; // invalid credentials
    }
}
