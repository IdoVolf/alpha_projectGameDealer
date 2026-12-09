package com.example.alpha_projectgamedealer.models;

public class ProductData {

    private String name;
    private double price;
    private String category;

    public ProductData(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }
}
