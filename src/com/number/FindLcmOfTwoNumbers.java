package com.number;

public class FindLcmOfTwoNumbers {

    public static void main(String[] args) {
        int first = 12;
        int second = 18;
        int a = first;
        int b = second;

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        long lcm = (long) first / a * second;

        System.out.println("LCM of " + first + " and " + second + " is: " + lcm);
    }
}
