package com.number;

public class FindProductOfDigits {

    public static void main(String[] args) {
        int number = 234;
        long temp = Math.abs((long) number);
        long product = 1;

        if (temp == 0) {
            product = 0;
        }

        while (temp > 0) {
            product = product * (temp % 10);
            temp = temp / 10;
        }

        System.out.println("Product of digits of " + number + " is: " + product);
    }
}
