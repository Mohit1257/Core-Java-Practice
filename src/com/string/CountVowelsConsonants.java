package com.string;

public class CountVowelsConsonants {

    public static void main(String[] args) {
        String input = "Java Programming Language";
        String text = input.toLowerCase();
        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("String     : " + input);
        System.out.println("Vowels     : " + vowels);
        System.out.println("Consonants : " + consonants);
    }
}
