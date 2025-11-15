package com.example.oranium.EcommerceProjectFinal.Model;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id") // FIXED
    private int id;

    @Column(name = "product_price")
    private double productPrice;

    @Column(name = "quantity")
    private int quantity;

    @Column(name = "amount")
    private double amount;

    @ManyToOne
    @JoinColumn(name = "user_id")  // also make sure this matches
    private User user;

    public Orders(int id, double productPrice, int quantity, double amount, User user) {
        this.id = id;
        this.productPrice = productPrice;
        this.quantity = quantity;
        this.amount = amount;
        this.user = user;
    }

    public Orders() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(double productPrice) {
        this.productPrice = productPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "Orders{" +
                "id=" + id +
                ", productPrice=" + productPrice +
                ", quantity=" + quantity +
                ", amount=" + amount +
                ", user=" + user +
                '}';
    }
// Constructors, Getters, Setters, toString...
}
