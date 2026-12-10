package com.loops;

public class ProductOfDigits {

    public static void main(String[] args) {
        int number = 234;
        int temp = number;
        int product = 1;
        if (temp < 0) {
            temp = -temp;
        }
        do {
            product = product * (temp % 10);
            temp = temp / 10;
        } while (temp != 0);
        System.out.println("Product of digits of " + number + " = " + product);
    }
}
