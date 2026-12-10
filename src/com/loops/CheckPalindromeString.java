package com.loops;

public class CheckPalindromeString {

    public static void main(String[] args) {
        String text = "madam";
        int start = 0;
        int end = text.length() - 1;
        boolean isPalindrome = true;
        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }
        if (isPalindrome) {
            System.out.println(text + " is a palindrome string");
        } else {
            System.out.println(text + " is not a palindrome string");
        }
    }
}
