package com.loops;

public class CheckStrongNumber {

    public static void main(String[] args) {
        int number = 145;
        int temp = number;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            int factorial = 1;
            for (int i = 1; i <= digit; i++) {
                factorial = factorial * i;
            }
            sum = sum + factorial;
            temp = temp / 10;
        }
        if (number > 0 && sum == number) {
            System.out.println(number + " is a strong number");
        } else {
            System.out.println(number + " is not a strong number");
        }
    }
}
