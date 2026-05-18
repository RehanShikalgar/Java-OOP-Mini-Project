package com.rehan.Elec_ConsoleApp;

class Phone extends SmartDevice implements Warranty {
    private int numberOfCameras;
    private boolean has5g;

    @Override
    public int getWarrantyYears() {
        return 1;
    }

    public Phone(String brand, String model, double price, int storage, int numberOfCameras, boolean has5g) {
        super(brand, model, price, storage);
        this.numberOfCameras = numberOfCameras;
        this.has5g = has5g;
    }

    public int getNumberOfCameras() {
        return numberOfCameras;
    }

    public boolean has5g() {
        return has5g;
    }
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Cameras : "+getNumberOfCameras());
        System.out.println("5g supported ? "+has5g());
        System.out.println("Warranty Years : "+getWarrantyYears());
    }
}
