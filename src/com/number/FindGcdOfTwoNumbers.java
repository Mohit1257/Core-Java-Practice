package com.number;

public class FindGcdOfTwoNumbers {

    public static void main(String[] args) {
        int first = 48;
        int second = 18;
        int a = first;
        int b = second;

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        System.out.println("GCD of " + first + " and " + second + " is: " + a);
    }
}
