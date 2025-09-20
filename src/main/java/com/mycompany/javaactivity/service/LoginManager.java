/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.service;
import com.mycompany.javaactivity.model.LoginModel;
/**
 *
 * @author Ian Humprey Coronado
 */
public interface LoginManager {
    LoginModel authenticate(String username, String password);
}
