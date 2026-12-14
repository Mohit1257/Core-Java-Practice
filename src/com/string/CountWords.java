package com.string;

public class CountWords {

    public static void main(String[] args) {
        String input = "  Java   is a   powerful programming language  ";
        String trimmed = input.trim();
        int count = 0;

        if (!trimmed.isEmpty()) {
            String[] words = trimmed.split("\\s+");
            count = words.length;
        }

        System.out.println("String      : " + input);
        System.out.println("Total Words : " + count);
    }
}
