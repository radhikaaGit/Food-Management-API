
package com.example.crud.model;

public class FoodModel {

    private Long id;
    private String name;
    private String desc;
    private double price;

    // Parameterized Constructor
    public FoodModel(Long id, String name, String desc, double price) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.price = price;
    }

    // Default Constructor
    public FoodModel() {
    }

    // ID
    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    // Name
    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Description
    public void setDesc(String desc) {
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    // Price
    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}
