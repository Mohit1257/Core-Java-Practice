package com.loops;

public class CheckArmstrongNumber {

    public static void main(String[] args) {
        int number = 153;
        int temp = number;
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }
        temp = number;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            int power = 1;
            for (int i = 1; i <= digits; i++) {
                power = power * digit;
            }
            sum = sum + power;
            temp = temp / 10;
        }
        if (number > 0 && sum == number) {
            System.out.println(number + " is an Armstrong number");
        } else {
            System.out.println(number + " is not an Armstrong number");
        }
    }
}
