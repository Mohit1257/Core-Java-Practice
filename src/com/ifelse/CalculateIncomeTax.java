package com.ifelse;

public class CalculateIncomeTax {
    public static void main(String[] args) {
        double income = 800000;
        double tax;

        if (income < 0) {
            System.out.println("Invalid Income");
        } else if (income <= 300000) {
            tax = 0;
            System.out.println("Tax = " + tax);
        } else if (income <= 600000) {
            tax = (income - 300000) * 0.05;
            System.out.println("Tax = " + tax);
        } else {
            tax = 300000 * 0.05 + (income - 600000) * 0.10;
            System.out.println("Tax = " + tax);
        }
    }
}