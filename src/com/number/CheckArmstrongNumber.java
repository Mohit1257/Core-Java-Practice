package com.number;

public class CheckArmstrongNumber {

    public static void main(String[] args) {
        int number = 153;
        int temp = number;
        int digitCount = 0;
        long sum = 0;

        if (number < 0) {
            System.out.println(number + " is not an Armstrong Number.");
        } else {
            if (number == 0) {
                digitCount = 1;
            }
            while (temp > 0) {
                digitCount++;
                temp = temp / 10;
            }

            temp = number;
            while (temp > 0) {
                int digit = temp % 10;
                long power = 1;
                for (int i = 1; i <= digitCount; i++) {
                    power = power * digit;
                }
                sum = sum + power;
                temp = temp / 10;
            }

            if (sum == number) {
                System.out.println(number + " is an Armstrong Number.");
            } else {
                System.out.println(number + " is not an Armstrong Number.");
            }
        }
    }
}
