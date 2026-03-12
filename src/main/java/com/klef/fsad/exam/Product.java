package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Product Entity Class
 * Mapped to the 'products' table in the 'fsadexam' database.
 * 
 * Package : com.klef.fsad.exam
 * Author  : KLEF FSAD Student
 */
@Entity
@Table(name = "products")
public class Product {

    // ─── Primary Key (Auto-Generated) ────────────────────────────────────────
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private int id;

    // ─── Product Name ─────────────────────────────────────────────────────────
    @Column(name = "product_name", nullable = false, length = 100)
    private String name;

    // ─── Product Description ──────────────────────────────────────────────────
    @Column(name = "product_description", length = 500)
    private String description;

    // ─── Manufacturing / Launch Date ──────────────────────────────────────────
    @Column(name = "product_date")
    private LocalDate date;

    // ─── Status (e.g., Active / Inactive / Discontinued) ─────────────────────
    @Column(name = "product_status", length = 20)
    private String status;

    // ─── Price ────────────────────────────────────────────────────────────────
    @Column(name = "product_price")
    private double price;

    // ─── Category ─────────────────────────────────────────────────────────────
    @Column(name = "product_category", length = 50)
    private String category;

    // ─── Stock Quantity ───────────────────────────────────────────────────────
    @Column(name = "product_quantity")
    private int quantity;

    // =========================================================================
    //  Constructors
    // =========================================================================

    /** Default constructor required by Hibernate */
    public Product() {}

    /** Full-argument constructor for easy object creation */
    public Product(String name, String description, LocalDate date,
                   String status, double price, String category, int quantity) {
        this.name        = name;
        this.description = description;
        this.date        = date;
        this.status      = status;
        this.price       = price;
        this.category    = category;
        this.quantity    = quantity;
    }

    // =========================================================================
    //  Getters & Setters
    // =========================================================================

    public int getId()                  { return id; }
    public void setId(int id)           { this.id = id; }

    public String getName()             { return name; }
    public void setName(String name)    { this.name = name; }

    public String getDescription()               { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate()               { return date; }
    public void setDate(LocalDate date)      { this.date = date; }

    public String getStatus()                { return status; }
    public void setStatus(String status)     { this.status = status; }

    public double getPrice()                 { return price; }
    public void setPrice(double price)       { this.price = price; }

    public String getCategory()              { return category; }
    public void setCategory(String category) { this.category = category; }

    public int getQuantity()                 { return quantity; }
    public void setQuantity(int quantity)    { this.quantity = quantity; }

    // =========================================================================
    //  toString – useful for printing records
    // =========================================================================
    @Override
    public String toString() {
        return "Product {"
             + "  id="          + id
             + ", name='"       + name        + '\''
             + ", description='"+ description + '\''
             + ", date="        + date
             + ", status='"     + status      + '\''
             + ", price="       + price
             + ", category='"   + category    + '\''
             + ", quantity="    + quantity
             + " }";
    }
}
