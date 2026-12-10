package com.loops;

public class ConvertBinaryToDecimal {

    public static void main(String[] args) {
        int binary = 11001;
        int temp = binary;
        int decimal = 0;
        int base = 1;
        while (temp > 0) {
            int digit = temp % 10;
            decimal = decimal + digit * base;
            base = base * 2;
            temp = temp / 10;
        }
        System.out.println("Decimal of " + binary + " = " + decimal);
    }
}
