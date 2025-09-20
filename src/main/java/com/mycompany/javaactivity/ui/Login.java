/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.ui;
import java.util.Scanner;

/**
 *
 * @author Ian Humprey Coronado
 */
public class Login {

    public void showLogin() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n\n\n\n\n***********************");
        System.out.println("*     LOGIN SCREEN    *");
        System.out.println("***********************");
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        // Admin
        if ("admin".equals(username) && "admin123".equals(password)) {
            System.out.println("Login successful!");
            Admin admin = new Admin();
            admin.showMenu(); // <--- call showMenu() instead of Admin()
            
        // Customer login (example credentials)
        } else if ("customer".equals(username) && "qwer".equals(password)) {
            System.out.println("Login successful!");
            Customer customer = new Customer();
            customer.show();
        } else {
            System.out.println("\nError: Invalid credentials!");
                        System.out.print("Press \"ENTER\" to continue...");
            try {
                System.in.read();
            } catch (Exception e) {
                // do nothing
            }
        }
    }
}