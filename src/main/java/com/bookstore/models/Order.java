package com.bookstore.models;

import java.util.Date;
import java.util.List;

public class Order {
    private int id;
    private int customerId;
    private List<CartItem> items;
    private Date orderDate;

    public Order(int id, int customerId, List<CartItem> items, Date orderDate) {
        this.id = id;
        this.customerId = customerId;
        this.items = items;
        this.orderDate = orderDate;
    }

    // Getters and Setters
    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public List<CartItem> getItems() { return items; }
    public Date getOrderDate() { return orderDate; }

    public void setId(int id) { this.id = id; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setItems(List<CartItem> items) { this.items = items; }
    public void setOrderDate(Date orderDate) { this.orderDate = orderDate; }
}
