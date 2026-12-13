package com.number;

public class CalculatePower {

    public static void main(String[] args) {
        int base = 2;
        int exponent = 10;
        long result = 1;

        if (exponent < 0) {
            System.out.println("Negative exponent is not supported.");
        } else {
            for (int i = 1; i <= exponent; i++) {
                result = result * base;
            }
            System.out.println(base + " raised to the power " + exponent + " is: " + result);
        }
    }
}
