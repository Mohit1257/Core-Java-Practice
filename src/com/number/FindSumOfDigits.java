package com.number;

public class FindSumOfDigits {

    public static void main(String[] args) {
        int number = 9876;
        long temp = Math.abs((long) number);
        int sum = 0;

        while (temp > 0) {
            sum = sum + (int) (temp % 10);
            temp = temp / 10;
        }

        System.out.println("Sum of digits of " + number + " is: " + sum);
    }
}
