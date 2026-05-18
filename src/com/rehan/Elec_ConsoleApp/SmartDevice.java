package com.rehan.Elec_ConsoleApp;

abstract class SmartDevice {
    private String brand;
    private String model;
    private double price;
    private int storage;

    public SmartDevice(String brand, String model, double price, int storage) {
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.storage = storage;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getPrice() {
        return price;
    }

    public int getStorage() {
        return storage;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    abstract double calculateDiscount();
    double finalPrice = price - calculateDiscount();

    public void displayInfo() {
        System.out.println("Brand : " + getBrand());
        System.out.println("Model : " + getModel());
        System.out.println("Price : " + getPrice());
        System.out.println("Storage : " + getStorage());
        System.out.println("Discount : " + calculateDiscount());
        System.out.println("Final Price : " + finalPrice);
    }

}
