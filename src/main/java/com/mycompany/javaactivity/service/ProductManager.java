/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.service;
import com.mycompany.javaactivity.model.Product;
import java.util.List;

/**
 *
 * @author Ian Humprey Coronado
 */

public interface ProductManager {
    void addProduct(String name, String price);
    void removeProduct(int id);
    List<Product> getAllProducts();
}
