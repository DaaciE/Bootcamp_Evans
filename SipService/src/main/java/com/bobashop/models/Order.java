package com.bobashop.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String customerName;
    private LocalDateTime dateTime;
    private List<Product> products;

    public Order(String customerName) {
        this.customerName = customerName;
        this.dateTime = LocalDateTime.now();
        this.products = new ArrayList<>();
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public List<Product> getProducts() {
        return List.copyOf(products);
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public void removeProduct(int index){
        products.remove(index);
    }

    public BigDecimal getTotal() {
        BigDecimal runningTotal = BigDecimal.ZERO;

        for (Product currentProduct : products) {
            runningTotal = runningTotal.add(currentProduct.getPrice());
        }
        return runningTotal;
    }

    public boolean isEmpty(){
        return products.isEmpty();
    }
}
