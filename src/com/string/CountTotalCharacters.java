package com.string;

public class CountTotalCharacters {

    public static void main(String[] args) {
        String input = "Java is fun";
        int count = 0;

        for (int i = 0; i < input.length(); i++) {
            count++;
        }

        System.out.println("String           : " + input);
        System.out.println("Total Characters : " + count);
    }
}
