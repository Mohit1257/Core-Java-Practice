package com.string;

public class RemoveAllWhiteSpaces {

    public static void main(String[] args) {
        String input = "  Java   is  fun to   learn  ";
        String result = input.replaceAll("\\s", "");

        System.out.println("Original String : [" + input + "]");
        System.out.println("Result String   : [" + result + "]");
    }
}
