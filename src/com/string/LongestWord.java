package com.string;

public class LongestWord {

    public static void main(String[] args) {
        String input = "Java is a powerful programming language";
        String[] words = input.trim().split("\\s+");
        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("String       : " + input);
        System.out.println("Longest Word : " + longest);
        System.out.println("Length       : " + longest.length());
    }
}
