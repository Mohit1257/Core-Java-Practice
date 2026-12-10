package com.loops;

public class CheckNeonNumber {

    public static void main(String[] args) {
        int number = 9;
        int square = number * number;
        int sum = 0;
        while (square > 0) {
            sum = sum + square % 10;
            square = square / 10;
        }
        if (number >= 0 && sum == number) {
            System.out.println(number + " is a neon number");
        } else {
            System.out.println(number + " is not a neon number");
        }
    }
}
