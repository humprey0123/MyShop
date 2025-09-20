/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.ui;
import com.mycompany.javaactivity.model.Order;
import com.mycompany.javaactivity.model.Product;
import java.util.Scanner;
import java.util.ArrayList;
import com.mycompany.javaactivity.service.Impl.OrderImpl;
import com.mycompany.javaactivity.service.Impl.ProductImpl;
import com.mycompany.javaactivity.service.ProductManager;
import com.mycompany.javaactivity.service.OrderManager;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Ian Humprey Coronado
 */
public class Admin {
    private final Scanner scanner = new Scanner(System.in);

    // Product manager
    // Pass the product list from ProductImpl to OrderImpl
ProductManager productManager = new ProductImpl(); 
OrderManager orderManager = new OrderImpl(((ProductImpl) productManager).getAllProducts());

    public void showMenu() {
        int choice;

        do {
            System.out.println("\n\n\n\n\n***********************");
            System.out.println("*    ADMINISTRATOR    *");
            System.out.println("***********************");
            System.out.println("1 - Manage Products");
            System.out.println("2 - Manage Orders");
            System.out.println(".......................");
            System.out.println("0 - Logout");
            System.out.print("\nWhat do you want to do : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> manageProductsUI();
                case 2 -> manageOrdersUI();
                case 0 -> System.out.println("Logging out...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void manageProductsUI() {
        int choice;
        do {
            System.out.println("\n\n\n\n\n***********************");
            System.out.println("*      Products       *");
            System.out.println("***********************");
            List<Product> products = productManager.getAllProducts();
            if (products.isEmpty()) {
                System.out.println("No products found.");
            } else {
                System.out.println("ID   Name    Price");
                products.forEach(p ->
                    System.out.println(p.getId() + "    " + p.getName() + "      " + p.getPrice())
                );
            }
            System.out.println(".......................");
            System.out.println("1 - Add Product");
            System.out.println("2 - Remove Product");
            System.out.println("0 - Back");
            System.out.print("\nWhat do you want to do : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.println("\n\n\n\n\n***********************");
                    System.out.println("*    Add Product      *");
                    System.out.println("***********************");

                    String name;
                    String priceInput;

                    // Get valid Name
                    while (true) {
                        System.out.print("Enter product name: ");
                        name = scanner.nextLine().trim();
                        if (name == null || name.isEmpty()) {
                            System.out.println("ERROR: Invalid input.");
                        } else {
                            break;
                        }
                    }

                    // Get valid Price
                    while (true) {
                        System.out.print("Enter product price: ");
                        priceInput = scanner.nextLine().trim();
                        try {
                            new BigDecimal(priceInput); // just to validate
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("ERROR: Invalid number.");
                        }
                    }

                    //  Confirm before adding
                    while (true) {
                        System.out.print("\nAre you sure you want to add this product (Y/N): ");
                        String confirm = scanner.nextLine().trim();

                        if (confirm.equalsIgnoreCase("Y")) {
                            productManager.addProduct(name, priceInput); // now compatible with ProductImpl
                            System.out.println("Product added successfully!");
                            System.out.println("Press \"ENTER\" to continue...");
                            scanner.nextLine(); // wait for Enter
                            break;
                        } else if (confirm.equalsIgnoreCase("N")) {
                            System.out.println("Action canceled.");
                            System.out.println("Press \"ENTER\" to continue...");
                            scanner.nextLine(); // wait for Enter
                            break;
                        } else {
                            System.out.println("ERROR: Invalid character.");
                        }
                    }
                }
                case 2 -> {
                    System.out.println("\n\n\n\n\n***********************");
                    System.out.println("*   Remove Product    *");
                    System.out.println("***********************");

                    if (products.isEmpty()) {
                        System.out.println("No products found.");
                        pause();
                        break;
                    }

                    products.forEach(p ->
                        System.out.println(p.getId() + "    " + p.getName() + "      " + p.getPrice())
                    );

                    int id;
                    while (true) {
                        System.out.print("Enter product ID to remove: ");
                        String input = scanner.nextLine().trim();

                        if (input.isEmpty()) {
                            System.out.println("ERROR: Invalid input.");
                            continue; // prompt again
                        }

                        try {
                            id = Integer.parseInt(input);
                            break; // valid number, exit loop
                        } catch (NumberFormatException e) {
                            System.out.println("ERROR: Invalid number.");
                        }
                    }

                    productManager.removeProduct(id);
                    System.out.println("Product removed successfully!");
                    pause();
                }
                case 0 -> System.out.println("Returning to Admin Menu...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void manageOrdersUI() {
        int choice;
        do {
            System.out.println("\n\n\n\n\n***********************");
            System.out.println("*       Orders        *");
            System.out.println("***********************");
            if (orderManager.getAllOrders().isEmpty()) {
                System.out.println("No orders found.");
            } else {
                System.out.println("Date\t\t               Reference Name\tPrice\tQty\tTotal\tStatus");
                orderManager.getAllOrders().forEach(o ->
                    System.out.println(o.getDate() + "\t" +
                                       o.getReference() + "  \t" +
                                       o.getProductName() + "\t" +
                                       o.getPrice() + "\t" +
                                       o.getQuantity() + "\t" +
                                       o.getTotal() + "\t" +
                                       o.getStatus())
                );
            }
            System.out.println(".......................");
            System.out.println("1 - Mark Order As Delivered");
            System.out.println("0 - Back");
            System.out.print("\nWhat do you want to do : ");

            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    if (orderManager.getAllOrders().isEmpty()) {
                        System.out.println("ERROR: No orders found.");
                        pause();
                    } else {
                        updateOrderStatusUI();
                    }
                }
                case 0 -> System.out.println(" ");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    private void updateOrderStatusUI() {
        while (true) {
            System.out.println("\n\n\n\n\n***********************");
            System.out.println("*  Update Order Status   *");
            System.out.println("***********************");
            String reference = scanner.nextLine().trim();

            if (reference.isEmpty()) {
                System.out.println("ERROR: Invalid input.");
                continue;
            }

            // check if order exists
            boolean exists = orderManager.getAllOrders().stream()
                    .anyMatch(o -> o.getReference().equals(reference));

            if (!exists) {
                System.out.println("ERROR: Order does not exist.");
                pause();
                return; // return to Manage Orders
            }

            // Confirm delivery
            while (true) {
                System.out.print("Are you sure you want to mark this order as delivered (Y/N) : ");
                String confirm = scanner.nextLine().trim().toUpperCase();
                if (confirm.equalsIgnoreCase("Y")) {
                    orderManager.updateOrderStatus(reference, "DELIVERED");
                    pause();
                    return; // back to Manage Orders
                } else if (confirm.equalsIgnoreCase("N")) {
                    System.out.println("Action canceled.");
                    pause();
                    return; // back to Manage Orders
                } else {
                    System.out.println("ERROR: Invalid character.");
                }
            }
        }
    }

    // helper pause method
    private void pause() {
        System.out.print("Press \"ENTER\" to continue...");
        scanner.nextLine();
    }
}