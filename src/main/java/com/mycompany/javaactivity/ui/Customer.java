/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.ui;
import com.mycompany.javaactivity.model.Order;
import com.mycompany.javaactivity.model.Product;
import com.mycompany.javaactivity.service.Impl.OrderImpl;
import com.mycompany.javaactivity.service.Impl.ProductImpl;
import com.mycompany.javaactivity.service.OrderManager;
import com.mycompany.javaactivity.service.ProductManager;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Ian Humprey Coronado
 */
public class Customer {
    private final Scanner scanner = new Scanner(System.in);

    private final ProductManager productManager = new ProductImpl();
    private final OrderManager orderManager = new OrderImpl(((ProductImpl) productManager).getAllProducts());

    public void show() {
        while (true) {
            System.out.println("\n\n\n\n\n***********************");
            System.out.println("*      CUSTOMER       *");
            System.out.println("***********************");
            System.out.println("1 - Shop");
            System.out.println("2 - My Orders");
            System.out.println(".......................");
            System.out.println("0 - Logout");
            System.out.print("\nWhat do you want to do? : ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> showShop();
                case "2" -> showMyOrders();
                case "0" -> {
                    return; // back to Welcome
                }
                default -> {
                    System.out.println("ERROR: Invalid input.");
                    pause();
                }
            }
        }
    }

    private void showShop() {
        while (true) {
            List<Product> products = productManager.getAllProducts();
            System.out.println("\n\n\n\n\n\n***********************");
            System.out.println("*        SHOP         *");
            System.out.println("***********************");

            if (products.isEmpty()) {
                System.out.println("No products found.");
                System.out.println("0 - Back");
                System.out.print("\nWhat do you want to order : ");
                String choice = scanner.nextLine();
                if ("0".equals(choice)) return;
                else {
                    System.out.println("ERROR: No products found.");
                    pause();
                }
            } else {
                System.out.println("ID  Name   Price");
                for (Product p : products) {
                    System.out.println(p.getId() + "   " + p.getName() + "    " + p.getPrice());
                }
                System.out.println(".......................");
                System.out.println("0 - Back");
                System.out.print("\nWhat do you want to order : ");
                String input = scanner.nextLine();
                if ("0".equals(input)) return;
                if (input.isBlank()) {
                    System.out.println("ERROR: Invalid input.");
                    pause();
                    continue;
                }
                int productId;
                try {
                    productId = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("ERROR: Invalid input. Product does not exist.");
                    pause();
                    continue;
                }
                Product selectedProduct = products.stream()
                        .filter(p -> p.getId() == productId)
                        .findFirst()
                        .orElse(null);
                if (selectedProduct == null) {
                    System.out.println("ERROR: Invalid input. Product does not exist.");
                    pause();
                    continue;
                }
                showPlaceOrder(selectedProduct);
            }
        }
    }

    private void showPlaceOrder(Product product) {
        while (true) {
            System.out.println("\n\n\n\n\n\n***********************");
            System.out.println("*     Place Order     *");
            System.out.println("***********************");
            System.out.println("Name  : " + product.getName());
            System.out.println("Price : Php " + product.getPrice());

            System.out.print("How many do you want : ");
            String input = scanner.nextLine();
            if (input.isBlank()) {
                System.out.println("ERROR: Invalid input.");
                continue;
            }
            int quantity;
            try {
                quantity = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("ERROR: Invalid number.");
                continue;
            }

            double total = product.getPrice().doubleValue() * quantity;
            System.out.println("That would be Php " + total + ".");
            System.out.print("Proceed with your order (Y/N) : ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("Y")) {
                orderManager.placeOrder(product.getId(), quantity);
                System.out.println("Order placed successfully.");
                pause();
                return;
            } else if (confirm.equalsIgnoreCase("N")) {
                System.out.println("Action canceled.");
                pause();
                return;
            } else {
                System.out.println("ERROR: Invalid character.");
            }
        }
    }

    private void showMyOrders() {
        System.out.println("\n\n\n\n\n\n***********************");
        System.out.println("*      My Orders      *");
        System.out.println("***********************");
        List<Order> orders = orderManager.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
        } else {
            System.out.println("Date                         Reference  Name  Price  Qty  Total  Status");
            for (Order o : orders) {
                System.out.println(o.getDate() + " " + o.getReference() + "      " + o.getProductName() + "    " +
                        o.getPrice() + "     " + o.getQuantity() + "    " + o.getTotal() + "     " + o.getStatus());
            }
        }
        System.out.println(".......................");  
        pause();
    }

    private void pause() {
        System.out.print("Press \"ENTER\" to continue...");
        scanner.nextLine();
    }
}