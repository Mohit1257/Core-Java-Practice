package com.string;

public class FirstCharUppercaseEachWord {

    public static void main(String[] args) {
        String input = "java is a powerful language";
        String[] words = input.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            result.append(Character.toUpperCase(word.charAt(0)));
            result.append(word.substring(1));
            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        System.out.println("Original String : " + input);
        System.out.println("Result String   : " + result);
    }
}
