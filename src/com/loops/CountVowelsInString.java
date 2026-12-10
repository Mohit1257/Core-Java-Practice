package com.loops;

public class CountVowelsInString {

    public static void main(String[] args) {
        String text = "Java Loops Practice";
        int vowels = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'
                    || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                vowels++;
            }
        }
        System.out.println("Text = " + text);
        System.out.println("Number of vowels = " + vowels);
    }
}
