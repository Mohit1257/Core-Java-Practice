package com.ifelse;

public class CalculateDiscount {
    public static void main(String[] args) {
        double amount = 6000;
        double discount;

        if (amount < 0) {
            System.out.println("Invalid Amount");
        } else if (amount >= 5000) {
            discount = amount * 0.20;
            System.out.println("Discount = " + discount);
            System.out.println("Final Amount = " + (amount - discount));
        } else if (amount >= 3000) {
            discount = amount * 0.10;
            System.out.println("Discount = " + discount);
            System.out.println("Final Amount = " + (amount - discount));
        } else {
            System.out.println("No Discount");
            System.out.println("Final Amount = " + amount);
        }
    }
}