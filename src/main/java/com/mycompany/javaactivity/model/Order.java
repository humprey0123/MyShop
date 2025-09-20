/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.javaactivity.model;
import java.math.BigDecimal;
import java.util.Date;
/**
 *
 * @author Ian Humprey Coronado
 */


public class Order {
    private Date date;
    private String reference;
    private String productName;
    private BigDecimal price;
    private int quantity;
    private BigDecimal total;
    private String status; // FOR_DELIVERY / DELIVERED

    public Order(Date date, String reference, String productName, BigDecimal price, int quantity, BigDecimal total, String status) {
        this.date = date;
        this.reference = reference;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.total = total;
        this.status = status;
    }

    public Date getDate() {
        return date;
    }

    public String getReference() {
        return reference;
    }

    public String getProductName() {
        return productName;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}