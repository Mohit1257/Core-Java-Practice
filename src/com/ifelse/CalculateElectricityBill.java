package com.ifelse;

public class CalculateElectricityBill {
    public static void main(String[] args) {
        int units = 150;
        double bill;

        if (units < 0) {
            System.out.println("Invalid Units");
        } else if (units <= 100) {
            bill = units * 2;
            System.out.println("Bill = " + bill);
        } else if (units <= 200) {
            bill = 100 * 2 + (units - 100) * 3;
            System.out.println("Bill = " + bill);
        } else {
            bill = 100 * 2 + 100 * 3 + (units - 200) * 5;
            System.out.println("Bill = " + bill);
        }
    }
}