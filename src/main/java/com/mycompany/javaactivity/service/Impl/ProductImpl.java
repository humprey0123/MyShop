/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.service.Impl;
import com.mycompany.javaactivity.model.Product;
import com.mycompany.javaactivity.service.ProductManager;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Ian Humprey Coronado
 */
public class ProductImpl implements ProductManager {
    private static final List<Product> products = new ArrayList<>(); // static for persistence
    private static int nextId = 1;

    @Override
    public void addProduct(String name, String price) {
        try {
            BigDecimal bdPrice = new BigDecimal(price);
            products.add(new Product(nextId++, name, bdPrice));
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Invalid number.");
        }
    }

    @Override
    public void removeProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }

    @Override
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }
}
