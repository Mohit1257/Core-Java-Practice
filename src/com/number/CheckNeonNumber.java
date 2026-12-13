package com.number;

public class CheckNeonNumber {

    public static void main(String[] args) {
        int number = 9;
        long square = (long) number * number;
        long temp = square;
        long sum = 0;

        if (number < 0) {
            System.out.println(number + " is not a Neon Number.");
        } else {
            while (temp > 0) {
                sum = sum + temp % 10;
                temp = temp / 10;
            }

            if (sum == number) {
                System.out.println(number + " is a Neon Number.");
            } else {
                System.out.println(number + " is not a Neon Number.");
            }
        }
    }
}
