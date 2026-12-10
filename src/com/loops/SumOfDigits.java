package com.loops;

public class SumOfDigits {

    public static void main(String[] args) {
        int number = 4592;
        int temp = number;
        int sum = 0;
        if (temp < 0) {
            temp = -temp;
        }
        while (temp != 0) {
            sum = sum + temp % 10;
            temp = temp / 10;
        }
        System.out.println("Sum of digits of " + number + " = " + sum);
    }
}
