package com.number;

public class CheckPalindromeNumber {

    public static void main(String[] args) {
        int number = 12321;
        long temp = number;
        long reversed = 0;

        if (number < 0) {
            System.out.println(number + " is not a Palindrome Number.");
        } else {
            while (temp > 0) {
                reversed = reversed * 10 + temp % 10;
                temp = temp / 10;
            }

            if (reversed == number) {
                System.out.println(number + " is a Palindrome Number.");
            } else {
                System.out.println(number + " is not a Palindrome Number.");
            }
        }
    }
}
