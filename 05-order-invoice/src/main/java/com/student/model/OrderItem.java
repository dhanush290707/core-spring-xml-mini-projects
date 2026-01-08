package com.student.model;

public class OrderItem {

    private String product;
    private int qty;
    private double price;

    // Getters and Setters
    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Business logic
    public double lineTotal() {
        return qty * price;
    }
}
