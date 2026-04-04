package com.example.inventory.model;

import jakarta.persistence.*;

@Entity // 1. Λέει στο JPA ότι αυτή η κλάση αντιστοιχεί σε πίνακα στη βάση
@Table(name = "products") // 2. Ορίζει το όνομα του πίνακα
public class Product {

    @Id // 3. Ορίζει το Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 4. Αυτόματο increment (1, 2, 3...)
    private Long id;

    @Column(nullable = false) // 5. Δεν επιτρέπεται να είναι κενό (Not Null)
    private String name;

    private Double price;

    private Integer stock;

    // Απαραίτητος ένας empty constructor για το JPA
    public Product() {}

    // Constructor για δική μας χρήση
    public Product(String name, Double price, Integer stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Getters και Setters (Απαραίτητα για να διαβάζει/γράφει το JPA)
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}