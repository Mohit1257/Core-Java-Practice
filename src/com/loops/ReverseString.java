package com.loops;

public class ReverseString {

    public static void main(String[] args) {
        String text = "Interview";
        String reversed = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed = reversed + text.charAt(i);
        }
        System.out.println("Original string = " + text);
        System.out.println("Reversed string = " + reversed);
    }
}
