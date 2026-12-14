package com.string;

public class ReverseStringUsingStringBuilder {

    public static void main(String[] args) {
        String input = "Hello World";
        StringBuilder builder = new StringBuilder(input);
        String reversed = builder.reverse().toString();

        System.out.println("Original String : " + input);
        System.out.println("Reversed String : " + reversed);
    }
}
