package com.vehicle.bike.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class BikeRequestDTO {

    @NotBlank(message = "Bike name is required")
    private String name;

    @NotBlank(message = "Brand is required")
    private String brand;

    @Min(value = 10000, message = "Price must be greater than 10000")
    private double price;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}