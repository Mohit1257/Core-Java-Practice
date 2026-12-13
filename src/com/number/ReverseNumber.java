package com.number;

public class ReverseNumber {

    public static void main(String[] args) {
        int number = -12345;
        boolean isNegative = number < 0;
        long temp = Math.abs((long) number);
        long reversed = 0;

        while (temp > 0) {
            long digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp = temp / 10;
        }

        if (isNegative) {
            reversed = -reversed;
        }

        System.out.println("Original number: " + number);
        System.out.println("Reversed number: " + reversed);
    }
}
