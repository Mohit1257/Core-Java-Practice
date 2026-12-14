package com.string;

public class RemoveExtraSpaces {

    public static void main(String[] args) {
        String input = "  Java    is   fun   to    learn  ";
        String result = input.trim().replaceAll("\\s+", " ");

        System.out.println("Original String : [" + input + "]");
        System.out.println("Result String   : [" + result + "]");
    }
}
