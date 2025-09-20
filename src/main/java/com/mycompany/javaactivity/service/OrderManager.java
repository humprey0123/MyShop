/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.service;
import com.mycompany.javaactivity.model.Order;
import java.util.List;

/**
 *
 * @author Ian Humprey Coronado
 */

public interface OrderManager {
    void placeOrder(int productId, int quantity);
    void updateOrderStatus(String reference, String status);
    List<Order> getAllOrders();
}