/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.service.Impl;
import com.mycompany.javaactivity.model.Order;
import com.mycompany.javaactivity.model.Product;
import com.mycompany.javaactivity.service.OrderManager;
import java.math.BigDecimal;
import java.util.*;

/**
 *
 * @author Ian Humprey Coronado
 */
public class OrderImpl implements OrderManager {
    private static final List<Order> orders = new ArrayList<>(); // static for persistence
    private static List<Product> products; // reference to shared product list

    public OrderImpl(List<Product> productsList) {
        products = productsList; // always points to the same product list
    }

    @Override
    public void placeOrder(int productId, int quantity) {
        Optional<Product> productOpt = products.stream()
                .filter(p -> p.getId() == productId)
                .findFirst();

        if (productOpt.isPresent()) {
            Product product = productOpt.get();
            BigDecimal total = product.getPrice().multiply(BigDecimal.valueOf(quantity));
            String reference = generateReference();
            orders.add(new Order(new Date(), reference, product.getName(),
                    product.getPrice(), quantity, total, "FOR_DELIVERY"));
            System.out.println("Order placed successfully.");
        } else {
            System.out.println("ERROR: Invalid input. Product does not exist.");
        }
    }

    @Override
    public void updateOrderStatus(String reference, String status) {
        for (Order order : orders) {
            if (order.getReference().equals(reference)) {
                order.setStatus(status);
                System.out.println("Order updated successfully.");
                return;
            }
        }
        System.out.println("ERROR: Order does not exist.");
    }

    @Override
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    private String generateReference() {
        Random random = new Random();
        StringBuilder ref = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            ref.append((char) ('A' + random.nextInt(26)));
        }
        return ref.toString();
    }
}
