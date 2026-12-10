package com.loops;

public class CheckPalindromeNumber {

    public static void main(String[] args) {
        int number = 12321;
        int temp = number;
        int reversed = 0;
        while (temp != 0) {
            reversed = reversed * 10 + temp % 10;
            temp = temp / 10;
        }
        if (number >= 0 && number == reversed) {
            System.out.println(number + " is a palindrome number");
        } else {
            System.out.println(number + " is not a palindrome number");
        }
    }
}
