package com.rehan.Elec_ConsoleApp;

import java.util.Scanner;


public class ConsoleApp {
    public static void printDevice(SmartDevice device) {         //LEARN MORE ABOUT THIS LINE
        device.displayInfo();
        System.out.println("----------------------");
    }

    public static void main(String[] args) {

        Phone phone = new Phone("Samsung", "S23", 80000, 256, 4, true);

        Laptop laptop = new Laptop("Dell", "Inspiron", 65000, 512, 16, "i7");

        Tablet tablet = new Tablet("Apple", "iPad Air", 60000, 128, 10.5, true);

        Scanner sc = new Scanner(System.in);
        int choice;

        do{
            System.out.println("\n_____Device Menu___________");
            System.out.println("1. show phone");
            System.out.println("2. show laptop");
            System.out.println("3.show tablet");
            System.out.println("4. exit");

            System.out.println("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    printDevice(phone);
                    break;

                case 2:
                    printDevice(laptop);
                    break;

                case 3:
                    printDevice(tablet);
                    break;

                case 4:
                    System.out.println("Loop Ended");
                    break;

                default:
                    System.out.println("Invalid choice. Choose again, choose 4 to exit.");
            }
        } while(choice != 4);
        sc.close();
    }
}

