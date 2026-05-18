package com.rehan.Elec_ConsoleApp;

class Tablet extends SmartDevice implements Warranty {
    private double screenSize;
    private boolean supportsPen;

    @Override
    public int getWarrantyYears() {
        return 1;
    }

    public Tablet(String brand, String model, double price, int storage, double screenSize, boolean supportsPen) {
        super(brand, model, price, storage);
        this.screenSize = screenSize;
        this.supportsPen = supportsPen;
    }

    public double getScreenSize() {
        return screenSize;
    }

    public boolean supportsPen() {
        return supportsPen;
    }
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.15;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Screen size : "+getScreenSize());
        System.out.println("Supports Pen : "+supportsPen());
        System.out.println("Warranty Years : "+getWarrantyYears());
    }
}


