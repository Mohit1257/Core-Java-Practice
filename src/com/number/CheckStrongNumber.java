package com.number;

public class CheckStrongNumber {

    public static void main(String[] args) {
        int number = 145;
        int temp = number;
        int sum = 0;

        if (number <= 0) {
            System.out.println(number + " is not a Strong Number.");
        } else {
            while (temp > 0) {
                int digit = temp % 10;
                int factorial = 1;
                for (int i = 1; i <= digit; i++) {
                    factorial = factorial * i;
                }
                sum = sum + factorial;
                temp = temp / 10;
            }

            if (sum == number) {
                System.out.println(number + " is a Strong Number.");
            } else {
                System.out.println(number + " is not a Strong Number.");
            }
        }
    }
}
