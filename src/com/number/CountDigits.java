package com.number;

public class CountDigits {

    public static void main(String[] args) {
        int number = 0;
        long temp = Math.abs((long) number);
        int count = 0;

        if (temp == 0) {
            count = 1;
        }

        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        System.out.println("Number of digits in " + number + " is: " + count);
    }
}
