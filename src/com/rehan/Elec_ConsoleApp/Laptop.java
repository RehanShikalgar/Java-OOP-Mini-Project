package com.rehan.Elec_ConsoleApp;

class Laptop extends SmartDevice implements Warranty {
    private int ram;
    private String processor;

    @Override
    public int getWarrantyYears() {
        return 2;
    }

    public Laptop(String brand, String model, double price, int storage, int ram, String processor) {
        super(brand, model, price, storage);
        this.ram = ram;
        this.processor = processor;
    }

    public int getRam() {
        return ram;
    }

    public String getProcessor() {
        return processor;
    }
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.12;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Ram : "+getRam());
        System.out.println("Processor : "+getProcessor());
        System.out.println("Warranty Years : "+getWarrantyYears());
    }
}
