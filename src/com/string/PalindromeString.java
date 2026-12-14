package com.string;

public class PalindromeString {

    public static void main(String[] args) {
        String input = "madam";
        String reversed = new StringBuilder(input).reverse().toString();

        if (input.equalsIgnoreCase(reversed)) {
            System.out.println(input + " is a palindrome string");
        } else {
            System.out.println(input + " is not a palindrome string");
        }
    }
}
