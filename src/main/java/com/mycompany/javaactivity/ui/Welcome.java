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
public class Welcome {
    private final Scanner scanner = new Scanner(System.in);

    public void show() {
        while (true) {
            System.out.println("\n\n\n\n\n***********************");
            System.out.println("* Welcome to My Shop! *");
            System.out.println("***********************");
            System.out.println("1 - Login");
            System.out.println(".......................");
            System.out.println("0 - Exit");
            System.out.print("\nWhat do you want to do? : ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    Login login = new Login();
                    login.showLogin(); // after login ends, come back here
                }
                case "0" -> {
                    System.out.println("Thank you for using our services!");
                    return; // safer than System.exit(0)
                }
                default -> {
                    System.out.println("ERROR: Invalid input.");
                    pause();
                }
            }
        }
    }

    private void pause() {
        System.out.print("Press \"ENTER\" to continue...");
        scanner.nextLine();
    }
}